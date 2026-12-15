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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nvc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public wtc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        mvc mvcVar = new mvc(getContext(), this.n, i);
        mvcVar.a = str2;
        int M = bm.q.x - bm.M(120.0f);
        TextView textView = mvcVar.c;
        StaticLayout c = nab.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        mvcVar.b.setImageResource(i);
        hashMap.put(str2, mvcVar);
        if (this.e) {
            this.b.add(mvcVar);
        } else {
            this.f = true;
            addView(mvcVar, l3f.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, bm.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        mvc mvcVar = (mvc) this.a.remove(str);
        this.n.m.remove(mvcVar);
        if (mvcVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(mvcVar);
            } else {
                if (this.b.remove(mvcVar)) {
                    return;
                }
                this.c.add(mvcVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return ss9.x(32.0f, childCount, childCount > 0 ? bm.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
