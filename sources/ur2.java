// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ur2 extends e11 {
    public wde R1;
    public boolean S1;
    public final FrameLayout T1;
    public final boolean U1;
    public final boolean V1;
    public int W1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ur2(Context context, TLRPC.Chat chat, long j, qhe qheVar) {
        super(2, 0, (krd) null, context, false);
        pc9 pc9Var;
        int i;
        int i2;
        pc9 pc9Var2;
        TLRPC.User b2 = kq7.w1(this.a).b2(Long.valueOf(j));
        TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = zfe.v(b2);
        this.U1 = yg2.V(O0);
        this.E1 = false;
        this.D1 = an.M(12.0f);
        this.n1.setTitle(F0());
        q0(ord.U6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        frameLayout.setPadding(0, an.M(3.0f), 0, an.M(3.0f));
        frameLayout.setLayoutParams(new bp9(-1, -2));
        pc9 pc9Var3 = new pc9(context, null);
        if (O0 != null) {
            pc9Var = pc9Var3;
            i = -1;
            pc9Var.t(O0, null, O0.title, qo6.H(' ', "Members", O0.participants_count), false, false);
        } else {
            pc9Var = pc9Var3;
            i = -1;
            if (b2 != null) {
                i2 = -1;
                pc9Var2 = pc9Var;
                pc9Var2.t(b2, null, dm3.l(b2), qo6.M0(2131753111, null), false, false);
                frameLayout.addView(pc9Var2, tzg.c(-2.0f, i2));
                oo9 oo9Var = this.m1;
                int i3 = this.v0;
                oo9Var.setPadding(i3, 0, i3, an.M(64.0f) + an.n);
                this.m1.z1();
                this.m1.setClipToPadding(false);
                this.m1.setOnItemClickListener(new t(this, (byte) 16));
                z71 z71Var = new z71(this.K0, context, true);
                if (chat == null) {
                    z71Var.setText(qo6.M0(yg2.w(27, chat) ? 2131751897 : 2131751894, null));
                } else {
                    z71Var.setText(qo6.M0(2131751862, null));
                }
                z71Var.f();
                z71Var.setOnClickListener(new b0(this, qheVar, chat, (byte) 25));
                this.b.addView(z71Var, tzg.f(48.0f, -1, 80, an.M(12.0f) + this.v0, 0, an.M(12.0f) + this.v0, an.M(12.0f) + an.n));
                this.R1.O(false);
            }
        }
        i2 = i;
        pc9Var2 = pc9Var;
        frameLayout.addView(pc9Var2, tzg.c(-2.0f, i2));
        oo9 oo9Var2 = this.m1;
        int i32 = this.v0;
        oo9Var2.setPadding(i32, 0, i32, an.M(64.0f) + an.n);
        this.m1.z1();
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new t(this, (byte) 16));
        z71 z71Var2 = new z71(this.K0, context, true);
        if (chat == null) {
        }
        z71Var2.f();
        z71Var2.setOnClickListener(new b0(this, qheVar, chat, (byte) 25));
        this.b.addView(z71Var2, tzg.f(48.0f, -1, 80, an.M(12.0f) + this.v0, 0, an.M(12.0f) + this.v0, an.M(12.0f) + an.n));
        this.R1.O(false);
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, false, new hc2(this, (byte) 7), this.K0);
        this.R1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return qo6.M0(this.V1 ? 2131751905 : 2131751900, null);
    }

    public final void U0(qhe qheVar, boolean z, boolean z2) {
        if (z2 && !z && !this.V1) {
            dl.M(getContext(), this.K0, qo6.M0(2131751893, null), qo6.M0(this.U1 ? 2131751896 : 2131751895, null), qo6.M0(2131754479, null), new pn7((Object) this, (Object) qheVar, z, (byte) 16)).show();
        } else {
            qheVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            int i = this.W1 + 1;
            oo9 oo9Var = this.m1;
            View b1 = oo9Var.b1(i);
            if (b1 instanceof wj9) {
                ((wj9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = oo9Var.b1(this.W1 + 2);
            if (b12 instanceof wj9) {
                ((wj9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
