// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lxa extends FrameLayout implements fq7 {
    public final ogf a;
    public final ave b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final jxa h;
    public b9f n;
    public String r;

    public lxa(Context context, boolean z, long j, int i, int i2, int i3, ave aveVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = aveVar;
        this.h = new jxa(i2, i, j, z);
        ogf ogfVar = new ogf(context, i2, i3, true, new kxa(this, (byte) 0), new mr9(this, (byte) 22), null, aveVar);
        this.a = ogfVar;
        addView(ogfVar, f2i.c(-1.0f, -1));
        ogfVar.setOnScrollListener(new uha(this, (byte) 6));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.F3;
        ogf ogfVar = this.a;
        if (i == i3) {
            ogfVar.j3.O(true);
            if (ogfVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < ogfVar.getChildCount(); i4++) {
                    if (!(ogfVar.getChildAt(i4) instanceof fl4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == jq7.J3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                ogfVar.j3.O(true);
            }
        } else {
            if (i != jq7.i4 || this.n == null || TextUtils.equals(this.r, c.F(this.c).A())) {
                return;
            }
            ogfVar.j3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            jq7.f(i).b(this, jq7.J3);
        } else {
            jq7.f(i).b(this, jq7.F3);
            if (this.e) {
                jq7.f(i).b(this, jq7.i4);
            }
        }
        this.a.j3.O(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            jq7.f(i).n(this, jq7.J3);
            return;
        }
        jq7.f(i).n(this, jq7.F3);
        if (this.e) {
            jq7.f(i).n(this, jq7.i4);
        }
    }
}
