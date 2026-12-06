// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class oaa implements sd9 {
    public final /* synthetic */ dkb a;
    public final /* synthetic */ cba b;

    public oaa(cba cbaVar, dkb dkbVar) {
        this.b = cbaVar;
        this.a = dkbVar;
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final qh7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        cba cbaVar = this.b;
        b83 b83Var = cbaVar.s;
        int i2 = cbaVar.w;
        if (!(view instanceof fa9)) {
            return false;
        }
        final fa9 fa9Var = (fa9) view;
        dkb dkbVar = this.a;
        if (dkbVar.w == null || (storyView = ((vaa) cbaVar.x.c.get(i)).b) == null || (X1 = (s1 = qh7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.z0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || nx2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = cbaVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = ijc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        sy5 I = sy5.I(dkbVar.w, b83Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(svb.w0(svb.h5, b83Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, fg6.a0(null, null, 2131744258, str), new Runnable(this) { // from class: maa
            public final /* synthetic */ oaa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                fa9 fa9Var2 = fa9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                qh7 qh7Var = s1;
                oaa oaaVar = this.b;
                switch (b3) {
                    case 0:
                        qh7Var.O1().m0(user.id, true, true);
                        cba cbaVar2 = oaaVar.b;
                        new h41(cbaVar2, cbaVar2.s).Q(R.raw.ic_ban, 36, fg6.a0(null, null, 2131744259, str3)).j();
                        fa9Var2.a(true, cbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        qh7Var.O1().m0(user.id, false, true);
                        cba cbaVar3 = oaaVar.b;
                        new h41(cbaVar3, cbaVar3.s).Q(R.raw.contact_check, 36, fg6.a0(null, null, 2131744057, str3)).j();
                        fa9Var2.a(true, cbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, fg6.a0(null, null, 2131744058, str2), new Runnable(this) { // from class: maa
            public final /* synthetic */ oaa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                fa9 fa9Var2 = fa9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                qh7 qh7Var = s1;
                oaa oaaVar = this.b;
                switch (b32) {
                    case 0:
                        qh7Var.O1().m0(user.id, true, true);
                        cba cbaVar2 = oaaVar.b;
                        new h41(cbaVar2, cbaVar2.s).Q(R.raw.ic_ban, 36, fg6.a0(null, null, 2131744259, str3)).j();
                        fa9Var2.a(true, cbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        qh7Var.O1().m0(user.id, false, true);
                        cba cbaVar3 = oaaVar.b;
                        new h41(cbaVar3, cbaVar3.s).Q(R.raw.contact_check, 36, fg6.a0(null, null, 2131744057, str3)).j();
                        fa9Var2.a(true, cbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: naa
            public final /* synthetic */ oaa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                fa9 fa9Var2 = fa9Var;
                TLRPC.User user = X1;
                qh7 qh7Var = s1;
                oaa oaaVar = this.b;
                switch (b5) {
                    case 0:
                        qh7Var.u(user.id);
                        cba cbaVar2 = oaaVar.b;
                        new h41(cbaVar2, cbaVar2.s).e(true).j();
                        fa9Var2.a(true, cbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        qh7Var.O1().m0(user.id, false, true);
                        qh7Var.u5(null, user.id);
                        cba cbaVar3 = oaaVar.b;
                        new h41(cbaVar3, cbaVar3.s).e(false).j();
                        fa9Var2.a(true, cbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, fg6.M0(2131753677, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, fg6.M0(2131743508, null), new Runnable(this) { // from class: naa
            public final /* synthetic */ oaa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                fa9 fa9Var2 = fa9Var;
                TLRPC.User user = X1;
                qh7 qh7Var = s1;
                oaa oaaVar = this.b;
                switch (b52) {
                    case 0:
                        qh7Var.u(user.id);
                        cba cbaVar2 = oaaVar.b;
                        new h41(cbaVar2, cbaVar2.s).e(true).j();
                        fa9Var2.a(true, cbaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        qh7Var.O1().m0(user.id, false, true);
                        qh7Var.u5(null, user.id);
                        cba cbaVar3 = oaaVar.b;
                        new h41(cbaVar3, cbaVar3.s).e(false).j();
                        fa9Var2.a(true, cbaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new rv7(this, X1, str2, fa9Var, storyView, (byte) 20), fg6.M0(2131744283, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = jm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            f87 f87Var = new f87(cbaVar.w, 3, b83Var, cbaVar.getContext(), arrayList);
            f87Var.setOnClickListener(new j05(this, arrayList, I, (byte) 21));
            I.q(f87Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            cbaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
