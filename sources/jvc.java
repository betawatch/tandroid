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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jvc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public stc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        ivc ivcVar = new ivc(getContext(), this.n, i);
        ivcVar.a = str2;
        int M = bm.q.x - bm.M(120.0f);
        TextView textView = ivcVar.c;
        StaticLayout c = kab.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        ivcVar.b.setImageResource(i);
        hashMap.put(str2, ivcVar);
        if (this.e) {
            this.b.add(ivcVar);
        } else {
            this.f = true;
            addView(ivcVar, h3f.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, bm.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        ivc ivcVar = (ivc) this.a.remove(str);
        this.n.m.remove(ivcVar);
        if (ivcVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(ivcVar);
            } else {
                if (this.b.remove(ivcVar)) {
                    return;
                }
                this.c.add(ivcVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return ps9.x(32.0f, childCount, childCount > 0 ? bm.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
