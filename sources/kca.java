// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class kca implements uf9 {
    public final /* synthetic */ qmb a;
    public final /* synthetic */ yca b;

    public kca(yca ycaVar, qmb qmbVar) {
        this.b = ycaVar;
        this.a = qmbVar;
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final mj7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        yca ycaVar = this.b;
        s83 s83Var = ycaVar.s;
        int i2 = ycaVar.w;
        if (!(view instanceof gc9)) {
            return false;
        }
        final gc9 gc9Var = (gc9) view;
        qmb qmbVar = this.a;
        if (qmbVar.w == null || (storyView = ((rca) ycaVar.x.c.get(i)).b) == null || (X1 = (s1 = mj7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.z0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || by2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = ycaVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = tlc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        t06 I = t06.I(qmbVar.w, s83Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(eyb.u0(eyb.b5, s83Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, ii6.a0(null, null, 2131744219, str), new Runnable(this) { // from class: ica
            public final /* synthetic */ kca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                gc9 gc9Var2 = gc9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                mj7 mj7Var = s1;
                kca kcaVar = this.b;
                switch (b3) {
                    case 0:
                        mj7Var.O1().m0(user.id, true, true);
                        yca ycaVar2 = kcaVar.b;
                        new m41(ycaVar2, ycaVar2.s).Q(R.raw.ic_ban, 36, ii6.a0(null, null, 2131744220, str3)).j();
                        gc9Var2.a(true, ycaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        mj7Var.O1().m0(user.id, false, true);
                        yca ycaVar3 = kcaVar.b;
                        new m41(ycaVar3, ycaVar3.s).Q(R.raw.contact_check, 36, ii6.a0(null, null, 2131744018, str3)).j();
                        gc9Var2.a(true, ycaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, ii6.a0(null, null, 2131744019, str2), new Runnable(this) { // from class: ica
            public final /* synthetic */ kca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                gc9 gc9Var2 = gc9Var;
                String str3 = str2;
                TLRPC.User user = X1;
                mj7 mj7Var = s1;
                kca kcaVar = this.b;
                switch (b32) {
                    case 0:
                        mj7Var.O1().m0(user.id, true, true);
                        yca ycaVar2 = kcaVar.b;
                        new m41(ycaVar2, ycaVar2.s).Q(R.raw.ic_ban, 36, ii6.a0(null, null, 2131744220, str3)).j();
                        gc9Var2.a(true, ycaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        mj7Var.O1().m0(user.id, false, true);
                        yca ycaVar3 = kcaVar.b;
                        new m41(ycaVar3, ycaVar3.s).Q(R.raw.contact_check, 36, ii6.a0(null, null, 2131744018, str3)).j();
                        gc9Var2.a(true, ycaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: jca
            public final /* synthetic */ kca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                gc9 gc9Var2 = gc9Var;
                TLRPC.User user = X1;
                mj7 mj7Var = s1;
                kca kcaVar = this.b;
                switch (b5) {
                    case 0:
                        mj7Var.u(user.id);
                        yca ycaVar2 = kcaVar.b;
                        new m41(ycaVar2, ycaVar2.s).e(true).j();
                        gc9Var2.a(true, ycaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        mj7Var.O1().m0(user.id, false, true);
                        mj7Var.u5(null, user.id);
                        yca ycaVar3 = kcaVar.b;
                        new m41(ycaVar3, ycaVar3.s).e(false).j();
                        gc9Var2.a(true, ycaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, ii6.M0(2131753678, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, ii6.M0(2131743469, null), new Runnable(this) { // from class: jca
            public final /* synthetic */ kca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                gc9 gc9Var2 = gc9Var;
                TLRPC.User user = X1;
                mj7 mj7Var = s1;
                kca kcaVar = this.b;
                switch (b52) {
                    case 0:
                        mj7Var.u(user.id);
                        yca ycaVar2 = kcaVar.b;
                        new m41(ycaVar2, ycaVar2.s).e(true).j();
                        gc9Var2.a(true, ycaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        mj7Var.O1().m0(user.id, false, true);
                        mj7Var.u5(null, user.id);
                        yca ycaVar3 = kcaVar.b;
                        new m41(ycaVar3, ycaVar3.s).e(false).j();
                        gc9Var2.a(true, ycaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new c98((Object) this, (Object) X1, (Object) str2, (Object) gc9Var, (Object) storyView, (byte) 20), ii6.M0(2131744244, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = qm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            w97 w97Var = new w97(ycaVar.w, 3, s83Var, ycaVar.getContext(), arrayList);
            w97Var.setOnClickListener(new ux4(this, arrayList, I, (byte) 22));
            I.q(w97Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            ycaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
