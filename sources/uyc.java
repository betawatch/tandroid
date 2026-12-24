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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uyc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public dxc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        tyc tycVar = new tyc(getContext(), this.n, i);
        tycVar.a = str2;
        int M = bm.q.x - bm.M(120.0f);
        TextView textView = tycVar.c;
        StaticLayout c = gcb.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        tycVar.b.setImageResource(i);
        hashMap.put(str2, tycVar);
        if (this.e) {
            this.b.add(tycVar);
        } else {
            this.f = true;
            addView(tycVar, n6f.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, bm.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        tyc tycVar = (tyc) this.a.remove(str);
        this.n.m.remove(tycVar);
        if (tycVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(tycVar);
            } else {
                if (this.b.remove(tycVar)) {
                    return;
                }
                this.c.add(tycVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return nu9.y(32.0f, childCount, childCount > 0 ? bm.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
