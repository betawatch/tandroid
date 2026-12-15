// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class mca implements wf9 {
    public final /* synthetic */ smb a;
    public final /* synthetic */ ada b;

    public mca(ada adaVar, smb smbVar) {
        this.b = adaVar;
        this.a = smbVar;
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final oj7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        ada adaVar = this.b;
        s83 s83Var = adaVar.s;
        int i2 = adaVar.w;
        if (!(view instanceof ic9)) {
            return false;
        }
        final ic9 ic9Var = (ic9) view;
        smb smbVar = this.a;
        if (smbVar.w == null || (storyView = ((tca) adaVar.x.c.get(i)).b) == null || (X1 = (s1 = oj7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.z0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || by2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = adaVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = wlc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        v06 I = v06.I(smbVar.w, s83Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(gyb.u0(gyb.b5, s83Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, ki6.a0(null, null, 2131744219, str), new Runnable(this) { // from class: kca
            public final /* synthetic */ mca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                ic9 ic9Var2 = ic9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                oj7 oj7Var = s1;
                mca mcaVar = this.b;
                switch (b3) {
                    case 0:
                        oj7Var.O1().m0(user.id, true, true);
                        ada adaVar2 = mcaVar.b;
                        new m41(adaVar2, adaVar2.s).Q(R.raw.ic_ban, 36, ki6.a0(null, null, 2131744220, str3)).j();
                        ic9Var2.a(true, adaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        oj7Var.O1().m0(user.id, false, true);
                        ada adaVar3 = mcaVar.b;
                        new m41(adaVar3, adaVar3.s).Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131744018, str3)).j();
                        ic9Var2.a(true, adaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, ki6.a0(null, null, 2131744019, str2), new Runnable(this) { // from class: kca
            public final /* synthetic */ mca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                ic9 ic9Var2 = ic9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                oj7 oj7Var = s1;
                mca mcaVar = this.b;
                switch (b32) {
                    case 0:
                        oj7Var.O1().m0(user.id, true, true);
                        ada adaVar2 = mcaVar.b;
                        new m41(adaVar2, adaVar2.s).Q(R.raw.ic_ban, 36, ki6.a0(null, null, 2131744220, str3)).j();
                        ic9Var2.a(true, adaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        oj7Var.O1().m0(user.id, false, true);
                        ada adaVar3 = mcaVar.b;
                        new m41(adaVar3, adaVar3.s).Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131744018, str3)).j();
                        ic9Var2.a(true, adaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: lca
            public final /* synthetic */ mca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                ic9 ic9Var2 = ic9Var;
                TLRPC.User user = X1;
                oj7 oj7Var = s1;
                mca mcaVar = this.b;
                switch (b5) {
                    case 0:
                        oj7Var.u(user.id);
                        ada adaVar2 = mcaVar.b;
                        new m41(adaVar2, adaVar2.s).e(true).j();
                        ic9Var2.a(true, adaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        oj7Var.O1().m0(user.id, false, true);
                        oj7Var.u5(null, user.id);
                        ada adaVar3 = mcaVar.b;
                        new m41(adaVar3, adaVar3.s).e(false).j();
                        ic9Var2.a(true, adaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, ki6.M0(2131753678, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, ki6.M0(2131743469, null), new Runnable(this) { // from class: lca
            public final /* synthetic */ mca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                ic9 ic9Var2 = ic9Var;
                TLRPC.User user = X1;
                oj7 oj7Var = s1;
                mca mcaVar = this.b;
                switch (b52) {
                    case 0:
                        oj7Var.u(user.id);
                        ada adaVar2 = mcaVar.b;
                        new m41(adaVar2, adaVar2.s).e(true).j();
                        ic9Var2.a(true, adaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        oj7Var.O1().m0(user.id, false, true);
                        oj7Var.u5(null, user.id);
                        ada adaVar3 = mcaVar.b;
                        new m41(adaVar3, adaVar3.s).e(false).j();
                        ic9Var2.a(true, adaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new e98((Object) this, (Object) X1, (Object) str2, (Object) ic9Var, (Object) storyView, (byte) 20), ki6.M0(2131744244, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = qm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            y97 y97Var = new y97(adaVar.w, 3, s83Var, adaVar.getContext(), arrayList);
            y97Var.setOnClickListener(new wx4(this, arrayList, I, (byte) 22));
            I.q(y97Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            adaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
