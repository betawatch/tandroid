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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class aif extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public jgf n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        zhf zhfVar = new zhf(getContext(), this.n, i);
        zhfVar.a = str2;
        int M = nm.q.x - nm.M(120.0f);
        TextView textView = zhfVar.c;
        StaticLayout c = t8b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        zhfVar.b.setImageResource(i);
        hashMap.put(str2, zhfVar);
        if (this.e) {
            this.b.add(zhfVar);
        } else {
            this.f = true;
            addView(zhfVar, nqh.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, nm.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        zhf zhfVar = (zhf) this.a.remove(str);
        this.n.m.remove(zhfVar);
        if (zhfVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(zhfVar);
            } else {
                if (this.b.remove(zhfVar)) {
                    return;
                }
                this.c.add(zhfVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return g59.x(32.0f, childCount, childCount > 0 ? nm.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
