// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jca implements tf9 {
    public final /* synthetic */ nmb a;
    public final /* synthetic */ xca b;

    public jca(xca xcaVar, nmb nmbVar) {
        this.b = xcaVar;
        this.a = nmbVar;
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final lj7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        xca xcaVar = this.b;
        s83 s83Var = xcaVar.s;
        int i2 = xcaVar.w;
        if (!(view instanceof fc9)) {
            return false;
        }
        final fc9 fc9Var = (fc9) view;
        nmb nmbVar = this.a;
        if (nmbVar.w == null || (storyView = ((qca) xcaVar.x.c.get(i)).b) == null || (X1 = (s1 = lj7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.z0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || by2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = xcaVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = rlc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        s06 I = s06.I(nmbVar.w, s83Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(cyb.u0(cyb.b5, s83Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, hi6.a0(null, null, 2131744219, str), new Runnable(this) { // from class: hca
            public final /* synthetic */ jca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                fc9 fc9Var2 = fc9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                lj7 lj7Var = s1;
                jca jcaVar = this.b;
                switch (b3) {
                    case 0:
                        lj7Var.O1().m0(user.id, true, true);
                        xca xcaVar2 = jcaVar.b;
                        new m41(xcaVar2, xcaVar2.s).Q(R.raw.ic_ban, 36, hi6.a0(null, null, 2131744220, str3)).j();
                        fc9Var2.a(true, xcaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        lj7Var.O1().m0(user.id, false, true);
                        xca xcaVar3 = jcaVar.b;
                        new m41(xcaVar3, xcaVar3.s).Q(R.raw.contact_check, 36, hi6.a0(null, null, 2131744018, str3)).j();
                        fc9Var2.a(true, xcaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, hi6.a0(null, null, 2131744019, str2), new Runnable(this) { // from class: hca
            public final /* synthetic */ jca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                fc9 fc9Var2 = fc9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                lj7 lj7Var = s1;
                jca jcaVar = this.b;
                switch (b32) {
                    case 0:
                        lj7Var.O1().m0(user.id, true, true);
                        xca xcaVar2 = jcaVar.b;
                        new m41(xcaVar2, xcaVar2.s).Q(R.raw.ic_ban, 36, hi6.a0(null, null, 2131744220, str3)).j();
                        fc9Var2.a(true, xcaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        lj7Var.O1().m0(user.id, false, true);
                        xca xcaVar3 = jcaVar.b;
                        new m41(xcaVar3, xcaVar3.s).Q(R.raw.contact_check, 36, hi6.a0(null, null, 2131744018, str3)).j();
                        fc9Var2.a(true, xcaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: ica
            public final /* synthetic */ jca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                fc9 fc9Var2 = fc9Var;
                TLRPC.User user = X1;
                lj7 lj7Var = s1;
                jca jcaVar = this.b;
                switch (b5) {
                    case 0:
                        lj7Var.u(user.id);
                        xca xcaVar2 = jcaVar.b;
                        new m41(xcaVar2, xcaVar2.s).e(true).j();
                        fc9Var2.a(true, xcaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        lj7Var.O1().m0(user.id, false, true);
                        lj7Var.u5(null, user.id);
                        xca xcaVar3 = jcaVar.b;
                        new m41(xcaVar3, xcaVar3.s).e(false).j();
                        fc9Var2.a(true, xcaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, hi6.M0(2131753678, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, hi6.M0(2131743469, null), new Runnable(this) { // from class: ica
            public final /* synthetic */ jca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                fc9 fc9Var2 = fc9Var;
                TLRPC.User user = X1;
                lj7 lj7Var = s1;
                jca jcaVar = this.b;
                switch (b52) {
                    case 0:
                        lj7Var.u(user.id);
                        xca xcaVar2 = jcaVar.b;
                        new m41(xcaVar2, xcaVar2.s).e(true).j();
                        fc9Var2.a(true, xcaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        lj7Var.O1().m0(user.id, false, true);
                        lj7Var.u5(null, user.id);
                        xca xcaVar3 = jcaVar.b;
                        new m41(xcaVar3, xcaVar3.s).e(false).j();
                        fc9Var2.a(true, xcaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new b98((Object) this, (Object) X1, (Object) str2, (Object) fc9Var, (Object) storyView, (byte) 20), hi6.M0(2131744244, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = qm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            v97 v97Var = new v97(xcaVar.w, 3, s83Var, xcaVar.getContext(), arrayList);
            v97Var.setOnClickListener(new tx4(this, arrayList, I, (byte) 22));
            I.q(v97Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            xcaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
