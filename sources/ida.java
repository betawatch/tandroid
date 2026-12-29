// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ida implements sg9 {
    public final /* synthetic */ lmb a;
    public final /* synthetic */ wda b;

    public ida(wda wdaVar, lmb lmbVar) {
        this.b = wdaVar;
        this.a = lmbVar;
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        final ruc rucVar;
        final mk7 w1;
        final k2d b2;
        boolean z;
        oac c;
        wda wdaVar = this.b;
        y73 y73Var = wdaVar.s;
        int i2 = wdaVar.w;
        if (!(view instanceof ld9)) {
            return false;
        }
        final ld9 ld9Var = (ld9) view;
        lmb lmbVar = this.a;
        if (lmbVar.w == null || (rucVar = ((pda) wdaVar.x.c.get(i)).b) == null || (b2 = (w1 = mk7.w1(i2)).b2(Long.valueOf(rucVar.user_id))) == null) {
            return false;
        }
        boolean z2 = w1.C0.indexOfKey(b2.id) >= 0;
        boolean z3 = b2.contact || jx2.r(i2).j0.get(Long.valueOf(b2.id)) != null;
        boolean b = wdaVar.b(rucVar);
        boolean M = w1.S1().M(rucVar);
        boolean D = faf.D(b2);
        String str = TextUtils.isEmpty(b2.first_name) ? TextUtils.isEmpty(b2.last_name) ? "" : b2.last_name : b2.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        h16 I = h16.I(lmbVar.w, y73Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(yle.u0(yle.b5, y73Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b3 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, fj6.a0(null, null, 2131744078, str), new Runnable(this) { // from class: gda
            public final /* synthetic */ ida b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                ruc rucVar2 = rucVar;
                ld9 ld9Var2 = ld9Var;
                String str3 = str2;
                k2d k2dVar = b2;
                mk7 mk7Var = w1;
                ida idaVar = this.b;
                switch (b4) {
                    case 0:
                        mk7Var.S1().m0(k2dVar.id, true, true);
                        wda wdaVar2 = idaVar.b;
                        new v41(wdaVar2, wdaVar2.s).Q(R.raw.ic_ban, 36, fj6.a0(null, null, 2131744079, str3)).j();
                        ld9Var2.a(true, wdaVar2.b(rucVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        mk7Var.S1().m0(k2dVar.id, false, true);
                        wda wdaVar3 = idaVar.b;
                        new v41(wdaVar3, wdaVar3.s).Q(R.raw.contact_check, 36, fj6.a0(null, null, 2131743877, str3)).j();
                        ld9Var2.a(true, wdaVar3.b(rucVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b4 = 1;
        I.l(R.drawable.msg_menu_stories, fj6.a0(null, null, 2131743878, str2), new Runnable(this) { // from class: gda
            public final /* synthetic */ ida b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                ruc rucVar2 = rucVar;
                ld9 ld9Var2 = ld9Var;
                String str3 = str2;
                k2d k2dVar = b2;
                mk7 mk7Var = w1;
                ida idaVar = this.b;
                switch (b42) {
                    case 0:
                        mk7Var.S1().m0(k2dVar.id, true, true);
                        wda wdaVar2 = idaVar.b;
                        new v41(wdaVar2, wdaVar2.s).Q(R.raw.ic_ban, 36, fj6.a0(null, null, 2131744079, str3)).j();
                        ld9Var2.a(true, wdaVar2.b(rucVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        mk7Var.S1().m0(k2dVar.id, false, true);
                        wda wdaVar3 = idaVar.b;
                        new v41(wdaVar3, wdaVar3.s).Q(R.raw.contact_check, 36, fj6.a0(null, null, 2131743877, str3)).j();
                        ld9Var2.a(true, wdaVar3.b(rucVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b5 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: hda
            public final /* synthetic */ ida b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                ruc rucVar2 = rucVar;
                ld9 ld9Var2 = ld9Var;
                k2d k2dVar = b2;
                mk7 mk7Var = w1;
                ida idaVar = this.b;
                switch (b6) {
                    case 0:
                        mk7Var.u(k2dVar.id);
                        wda wdaVar2 = idaVar.b;
                        new v41(wdaVar2, wdaVar2.s).e(true).j();
                        ld9Var2.a(true, wdaVar2.b(rucVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        mk7Var.S1().m0(k2dVar.id, false, true);
                        mk7Var.y5(null, k2dVar.id);
                        wda wdaVar3 = idaVar.b;
                        new v41(wdaVar3, wdaVar3.s).e(false).j();
                        ld9Var2.a(true, wdaVar3.b(rucVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, fj6.M0(2131753646, null), (z3 || z2 || D) ? false : true, true);
        final byte b6 = 1;
        I.l(R.drawable.msg_block, fj6.M0(2131743326, null), new Runnable(this) { // from class: hda
            public final /* synthetic */ ida b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b6;
                ruc rucVar2 = rucVar;
                ld9 ld9Var2 = ld9Var;
                k2d k2dVar = b2;
                mk7 mk7Var = w1;
                ida idaVar = this.b;
                switch (b62) {
                    case 0:
                        mk7Var.u(k2dVar.id);
                        wda wdaVar2 = idaVar.b;
                        new v41(wdaVar2, wdaVar2.s).e(true).j();
                        ld9Var2.a(true, wdaVar2.b(rucVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        mk7Var.S1().m0(k2dVar.id, false, true);
                        mk7Var.y5(null, k2dVar.id);
                        wda wdaVar3 = idaVar.b;
                        new v41(wdaVar3, wdaVar3.s).e(false).j();
                        ld9Var2.a(true, wdaVar3.b(rucVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new rm7(this, b2, str2, ld9Var, rucVar, (byte) 22), fj6.M0(2131744103, null), z3 && !D, true);
        TLRPC.Reaction reaction = rucVar.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = cn.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            za7 za7Var = new za7(wdaVar.w, 3, y73Var, wdaVar.getContext(), arrayList);
            za7Var.setOnClickListener(new l35(this, arrayList, I, (byte) 21));
            I.q(za7Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            wdaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
