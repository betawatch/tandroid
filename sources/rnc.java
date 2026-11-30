// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rnc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public bmc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        qnc qncVar = new qnc(getContext(), this.n, i);
        qncVar.a = str2;
        int M = gl.q.x - gl.M(120.0f);
        TextView textView = qncVar.c;
        StaticLayout c = c3b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        qncVar.b.setImageResource(i);
        hashMap.put(str2, qncVar);
        if (this.e) {
            this.b.add(qncVar);
        } else {
            this.f = true;
            addView(qncVar, que.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, gl.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        qnc qncVar = (qnc) this.a.remove(str);
        this.n.m.remove(qncVar);
        if (qncVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(qncVar);
            } else {
                if (this.b.remove(qncVar)) {
                    return;
                }
                this.c.add(qncVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return ck9.y(32.0f, childCount, childCount > 0 ? gl.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
