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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rsc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public brc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        qsc qscVar = new qsc(getContext(), this.n, i);
        qscVar.a = str2;
        int M = pl.q.x - pl.M(120.0f);
        TextView textView = qscVar.c;
        StaticLayout c = u7b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        qscVar.b.setImageResource(i);
        hashMap.put(str2, qscVar);
        if (this.e) {
            this.b.add(qscVar);
        } else {
            this.f = true;
            addView(qscVar, j0f.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, pl.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        qsc qscVar = (qsc) this.a.remove(str);
        this.n.m.remove(qscVar);
        if (qscVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(qscVar);
            } else {
                if (this.b.remove(qscVar)) {
                    return;
                }
                this.c.add(qscVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return io9.y(32.0f, childCount, childCount > 0 ? pl.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
