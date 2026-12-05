// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class daa implements jd9 {
    public final /* synthetic */ ujb a;
    public final /* synthetic */ raa b;

    public daa(raa raaVar, ujb ujbVar) {
        this.b = raaVar;
        this.a = ujbVar;
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final kh7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        raa raaVar = this.b;
        w73 w73Var = raaVar.s;
        int i2 = raaVar.w;
        if (!(view instanceof w99)) {
            return false;
        }
        final w99 w99Var = (w99) view;
        ujb ujbVar = this.a;
        if (ujbVar.w == null || (storyView = ((kaa) raaVar.x.c.get(i)).b) == null || (X1 = (s1 = kh7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.z0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || ix2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = raaVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = bjc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        ny5 I = ny5.I(ujbVar.w, w73Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(lvb.v0(lvb.h5, w73Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, ag6.a0(null, null, 2131744257, str), new Runnable(this) { // from class: baa
            public final /* synthetic */ daa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                w99 w99Var2 = w99Var;
                String str3 = str2;
                TLRPC.User user = X1;
                kh7 kh7Var = s1;
                daa daaVar = this.b;
                switch (b3) {
                    case 0:
                        kh7Var.O1().m0(user.id, true, true);
                        raa raaVar2 = daaVar.b;
                        new c41(raaVar2, raaVar2.s).Q(R.raw.ic_ban, 36, ag6.a0(null, null, 2131744258, str3)).j();
                        w99Var2.a(true, raaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        kh7Var.O1().m0(user.id, false, true);
                        raa raaVar3 = daaVar.b;
                        new c41(raaVar3, raaVar3.s).Q(R.raw.contact_check, 36, ag6.a0(null, null, 2131744056, str3)).j();
                        w99Var2.a(true, raaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, ag6.a0(null, null, 2131744057, str2), new Runnable(this) { // from class: baa
            public final /* synthetic */ daa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                w99 w99Var2 = w99Var;
                String str3 = str2;
                TLRPC.User user = X1;
                kh7 kh7Var = s1;
                daa daaVar = this.b;
                switch (b32) {
                    case 0:
                        kh7Var.O1().m0(user.id, true, true);
                        raa raaVar2 = daaVar.b;
                        new c41(raaVar2, raaVar2.s).Q(R.raw.ic_ban, 36, ag6.a0(null, null, 2131744258, str3)).j();
                        w99Var2.a(true, raaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        kh7Var.O1().m0(user.id, false, true);
                        raa raaVar3 = daaVar.b;
                        new c41(raaVar3, raaVar3.s).Q(R.raw.contact_check, 36, ag6.a0(null, null, 2131744056, str3)).j();
                        w99Var2.a(true, raaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: caa
            public final /* synthetic */ daa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                w99 w99Var2 = w99Var;
                TLRPC.User user = X1;
                kh7 kh7Var = s1;
                daa daaVar = this.b;
                switch (b5) {
                    case 0:
                        kh7Var.u(user.id);
                        raa raaVar2 = daaVar.b;
                        new c41(raaVar2, raaVar2.s).e(true).j();
                        w99Var2.a(true, raaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        kh7Var.O1().m0(user.id, false, true);
                        kh7Var.u5(null, user.id);
                        raa raaVar3 = daaVar.b;
                        new c41(raaVar3, raaVar3.s).e(false).j();
                        w99Var2.a(true, raaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, ag6.M0(2131753677, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, ag6.M0(2131743507, null), new Runnable(this) { // from class: caa
            public final /* synthetic */ daa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                w99 w99Var2 = w99Var;
                TLRPC.User user = X1;
                kh7 kh7Var = s1;
                daa daaVar = this.b;
                switch (b52) {
                    case 0:
                        kh7Var.u(user.id);
                        raa raaVar2 = daaVar.b;
                        new c41(raaVar2, raaVar2.s).e(true).j();
                        w99Var2.a(true, raaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        kh7Var.O1().m0(user.id, false, true);
                        kh7Var.u5(null, user.id);
                        raa raaVar3 = daaVar.b;
                        new c41(raaVar3, raaVar3.s).e(false).j();
                        w99Var2.a(true, raaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new kv7(this, X1, str2, w99Var, storyView, (byte) 20), ag6.M0(2131744282, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = em.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            z77 z77Var = new z77(raaVar.w, 3, w73Var, raaVar.getContext(), arrayList);
            z77Var.setOnClickListener(new d05(this, arrayList, I, (byte) 21));
            I.q(z77Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            raaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
