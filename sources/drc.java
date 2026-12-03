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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class drc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public mpc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        crc crcVar = new crc(getContext(), this.n, i);
        crcVar.a = str2;
        int M = pl.q.x - pl.M(120.0f);
        TextView textView = crcVar.c;
        StaticLayout c = g6b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        crcVar.b.setImageResource(i);
        hashMap.put(str2, crcVar);
        if (this.e) {
            this.b.add(crcVar);
        } else {
            this.f = true;
            addView(crcVar, sye.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, pl.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        crc crcVar = (crc) this.a.remove(str);
        this.n.m.remove(crcVar);
        if (crcVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(crcVar);
            } else {
                if (this.b.remove(crcVar)) {
                    return;
                }
                this.c.add(crcVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return ep9.x(32.0f, childCount, childCount > 0 ? pl.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
