// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jba implements xe9 {
    public final /* synthetic */ zkb a;
    public final /* synthetic */ xba b;

    public jba(xba xbaVar, zkb zkbVar) {
        this.b = xbaVar;
        this.a = zkbVar;
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final xi7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        xba xbaVar = this.b;
        g83 g83Var = xbaVar.s;
        int i2 = xbaVar.w;
        if (!(view instanceof kb9)) {
            return false;
        }
        final kb9 kb9Var = (kb9) view;
        zkb zkbVar = this.a;
        if (zkbVar.w == null || (storyView = ((qba) xbaVar.x.c.get(i)).b) == null || (X1 = (s1 = xi7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.z0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || sx2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = xbaVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = bkc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        wz5 I = wz5.I(zkbVar.w, g83Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(nwb.w0(nwb.h5, g83Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, kh6.a0(null, null, 2131744249, str), new Runnable(this) { // from class: hba
            public final /* synthetic */ jba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                kb9 kb9Var2 = kb9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                xi7 xi7Var = s1;
                jba jbaVar = this.b;
                switch (b3) {
                    case 0:
                        xi7Var.O1().m0(user.id, true, true);
                        xba xbaVar2 = jbaVar.b;
                        new m41(xbaVar2, xbaVar2.s).Q(R.raw.ic_ban, 36, kh6.a0(null, null, 2131744250, str3)).j();
                        kb9Var2.a(true, xbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        xi7Var.O1().m0(user.id, false, true);
                        xba xbaVar3 = jbaVar.b;
                        new m41(xbaVar3, xbaVar3.s).Q(R.raw.contact_check, 36, kh6.a0(null, null, 2131744048, str3)).j();
                        kb9Var2.a(true, xbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, kh6.a0(null, null, 2131744049, str2), new Runnable(this) { // from class: hba
            public final /* synthetic */ jba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                kb9 kb9Var2 = kb9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                xi7 xi7Var = s1;
                jba jbaVar = this.b;
                switch (b32) {
                    case 0:
                        xi7Var.O1().m0(user.id, true, true);
                        xba xbaVar2 = jbaVar.b;
                        new m41(xbaVar2, xbaVar2.s).Q(R.raw.ic_ban, 36, kh6.a0(null, null, 2131744250, str3)).j();
                        kb9Var2.a(true, xbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        xi7Var.O1().m0(user.id, false, true);
                        xba xbaVar3 = jbaVar.b;
                        new m41(xbaVar3, xbaVar3.s).Q(R.raw.contact_check, 36, kh6.a0(null, null, 2131744048, str3)).j();
                        kb9Var2.a(true, xbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: iba
            public final /* synthetic */ jba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                kb9 kb9Var2 = kb9Var;
                TLRPC.User user = X1;
                xi7 xi7Var = s1;
                jba jbaVar = this.b;
                switch (b5) {
                    case 0:
                        xi7Var.u(user.id);
                        xba xbaVar2 = jbaVar.b;
                        new m41(xbaVar2, xbaVar2.s).e(true).j();
                        kb9Var2.a(true, xbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        xi7Var.O1().m0(user.id, false, true);
                        xi7Var.u5(null, user.id);
                        xba xbaVar3 = jbaVar.b;
                        new m41(xbaVar3, xbaVar3.s).e(false).j();
                        kb9Var2.a(true, xbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, kh6.M0(2131753677, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, kh6.M0(2131743499, null), new Runnable(this) { // from class: iba
            public final /* synthetic */ jba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                kb9 kb9Var2 = kb9Var;
                TLRPC.User user = X1;
                xi7 xi7Var = s1;
                jba jbaVar = this.b;
                switch (b52) {
                    case 0:
                        xi7Var.u(user.id);
                        xba xbaVar2 = jbaVar.b;
                        new m41(xbaVar2, xbaVar2.s).e(true).j();
                        kb9Var2.a(true, xbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        xi7Var.O1().m0(user.id, false, true);
                        xi7Var.u5(null, user.id);
                        xba xbaVar3 = jbaVar.b;
                        new m41(xbaVar3, xbaVar3.s).e(false).j();
                        kb9Var2.a(true, xbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new ww7(this, X1, str2, kb9Var, storyView, (byte) 22), kh6.M0(2131744274, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = qm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            j97 j97Var = new j97(xbaVar.w, 3, g83Var, xbaVar.getContext(), arrayList);
            j97Var.setOnClickListener(new n15(this, arrayList, I, (byte) 21));
            I.q(j97Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            xbaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
