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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class crc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public lpc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        brc brcVar = new brc(getContext(), this.n, i);
        brcVar.a = str2;
        int M = ol.q.x - ol.M(120.0f);
        TextView textView = brcVar.c;
        StaticLayout c = f6b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        brcVar.b.setImageResource(i);
        hashMap.put(str2, brcVar);
        if (this.e) {
            this.b.add(brcVar);
        } else {
            this.f = true;
            addView(brcVar, sye.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, ol.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        brc brcVar = (brc) this.a.remove(str);
        this.n.m.remove(brcVar);
        if (brcVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(brcVar);
            } else {
                if (this.b.remove(brcVar)) {
                    return;
                }
                this.c.add(brcVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return cn9.y(32.0f, childCount, childCount > 0 ? ol.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
