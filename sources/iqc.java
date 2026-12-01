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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class iqc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public roc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        hqc hqcVar = new hqc(getContext(), this.n, i);
        hqcVar.a = str2;
        int M = gl.q.x - gl.M(120.0f);
        TextView textView = hqcVar.c;
        StaticLayout c = n5b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        hqcVar.b.setImageResource(i);
        hashMap.put(str2, hqcVar);
        if (this.e) {
            this.b.add(hqcVar);
        } else {
            this.f = true;
            addView(hqcVar, vxe.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, gl.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        hqc hqcVar = (hqc) this.a.remove(str);
        this.n.m.remove(hqcVar);
        if (hqcVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(hqcVar);
            } else {
                if (this.b.remove(hqcVar)) {
                    return;
                }
                this.c.add(hqcVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return nm9.y(32.0f, childCount, childCount > 0 ? gl.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
