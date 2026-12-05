// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ap2 extends mz0 {
    public ahc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ap2(Context context, TLRPC.Chat chat, long j, fkc fkcVar) {
        super((hvb) null, context, false);
        t19 t19Var;
        int i;
        int i2;
        t19 t19Var2;
        TLRPC.User X1 = kh7.s1(this.a).X1(Long.valueOf(j));
        TLRPC.Chat M0 = kh7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = bjc.v(X1);
        this.R1 = ne2.V(M0);
        this.B1 = false;
        this.A1 = pl.M(12.0f);
        this.k1.setTitle(E0());
        p0(lvb.a7);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        frameLayout.setPadding(0, pl.M(3.0f), 0, pl.M(3.0f));
        frameLayout.setLayoutParams(new ge9(-1, -2));
        t19 t19Var3 = new t19(context, null);
        if (M0 != null) {
            t19Var = t19Var3;
            i = -1;
            t19Var.x(M0, null, M0.title, ag6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            t19Var = t19Var3;
            i = -1;
            if (X1 != null) {
                i2 = -1;
                t19Var2 = t19Var;
                t19Var2.x(X1, null, uh3.l(X1), ag6.M0(2131753141, null), false, false);
                frameLayout.addView(t19Var2, j0f.c(-2.0f, i2));
                td9 td9Var = this.j1;
                int i3 = this.s0;
                td9Var.setPadding(i3, 0, i3, pl.M(64.0f) + pl.n);
                this.j1.x1();
                this.j1.setClipToPadding(false);
                this.j1.setOnItemClickListener(new u(this, (byte) 15));
                b61 b61Var = new b61(this.H0, context, true);
                if (chat == null) {
                    b61Var.setText(ag6.M0(ne2.w(27, chat) ? 2131751931 : 2131751928, null));
                } else {
                    b61Var.setText(ag6.M0(2131751896, null));
                }
                b61Var.f();
                b61Var.setOnClickListener(new c0(this, fkcVar, chat, (byte) 25));
                this.b.addView(b61Var, j0f.f(48.0f, -1, 80, pl.M(12.0f) + this.s0, 0, pl.M(12.0f) + this.s0, pl.M(12.0f) + pl.n));
                this.O1.O(false);
            }
        }
        i2 = i;
        t19Var2 = t19Var;
        frameLayout.addView(t19Var2, j0f.c(-2.0f, i2));
        td9 td9Var2 = this.j1;
        int i32 = this.s0;
        td9Var2.setPadding(i32, 0, i32, pl.M(64.0f) + pl.n);
        this.j1.x1();
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new u(this, (byte) 15));
        b61 b61Var2 = new b61(this.H0, context, true);
        if (chat == null) {
        }
        b61Var2.f();
        b61Var2.setOnClickListener(new c0(this, fkcVar, chat, (byte) 25));
        this.b.addView(b61Var2, j0f.f(48.0f, -1, 80, pl.M(12.0f) + this.s0, 0, pl.M(12.0f) + this.s0, pl.M(12.0f) + pl.n));
        this.O1.O(false);
    }

    @Override // mz0
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, false, new ba2(this, (byte) 7), this.H0);
        this.O1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        return ag6.M0(this.S1 ? 2131751939 : 2131751934, null);
    }

    public final void T0(fkc fkcVar, boolean z, boolean z2) {
        if (z2 && !z && !this.S1) {
            rj.M(getContext(), this.H0, ag6.M0(2131751927, null), ag6.M0(this.R1 ? 2131751930 : 2131751929, null), ag6.M0(2131754479, null), new re7((Object) this, (Object) fkcVar, z, (byte) 15)).show();
        } else {
            fkcVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            int i = this.T1 + 1;
            td9 td9Var = this.j1;
            View Y0 = td9Var.Y0(i);
            if (Y0 instanceof a99) {
                ((a99) Y0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Y02 = td9Var.Y0(this.T1 + 2);
            if (Y02 instanceof a99) {
                ((a99) Y02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
