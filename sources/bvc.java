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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bvc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public ktc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        avc avcVar = new avc(getContext(), this.n, i);
        avcVar.a = str2;
        int M = bm.q.x - bm.M(120.0f);
        TextView textView = avcVar.c;
        StaticLayout c = hab.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        avcVar.b.setImageResource(i);
        hashMap.put(str2, avcVar);
        if (this.e) {
            this.b.add(avcVar);
        } else {
            this.f = true;
            addView(avcVar, x2f.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, bm.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        avc avcVar = (avc) this.a.remove(str);
        this.n.m.remove(avcVar);
        if (avcVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(avcVar);
            } else {
                if (this.b.remove(avcVar)) {
                    return;
                }
                this.c.add(avcVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return ms9.x(32.0f, childCount, childCount > 0 ? bm.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
