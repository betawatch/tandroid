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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class itc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public rrc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        htc htcVar = new htc(getContext(), this.n, i);
        htcVar.a = str2;
        int M = am.q.x - am.M(120.0f);
        TextView textView = htcVar.c;
        StaticLayout c = u8b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        htcVar.b.setImageResource(i);
        hashMap.put(str2, htcVar);
        if (this.e) {
            this.b.add(htcVar);
        } else {
            this.f = true;
            addView(htcVar, b1f.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, am.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        htc htcVar = (htc) this.a.remove(str);
        this.n.m.remove(htcVar);
        if (htcVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(htcVar);
            } else {
                if (this.b.remove(htcVar)) {
                    return;
                }
                this.c.add(htcVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return gp9.y(32.0f, childCount, childCount > 0 ? am.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
