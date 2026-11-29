// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class d6a implements k99 {
    public final /* synthetic */ lfb a;
    public final /* synthetic */ r6a b;

    public d6a(r6a r6aVar, lfb lfbVar) {
        this.b = r6aVar;
        this.a = lfbVar;
    }

    @Override // k99
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final ye7 t1;
        final TLRPC.User Y1;
        boolean z;
        TLRPC.InputStickerSet c;
        r6a r6aVar = this.b;
        f73 f73Var = r6aVar.s;
        int i2 = r6aVar.w;
        if (!(view instanceof t59)) {
            return false;
        }
        final t59 t59Var = (t59) view;
        lfb lfbVar = this.a;
        if (lfbVar.w == null || (storyView = ((k6a) r6aVar.x.c.get(i)).b) == null || (Y1 = (t1 = ye7.t1(i2)).Y1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = t1.x0.indexOfKey(Y1.id) >= 0;
        boolean z3 = Y1.contact || rw2.r(i2).g0.get(Long.valueOf(Y1.id)) != null;
        boolean b = r6aVar.b(storyView);
        boolean M = t1.P1().M(storyView);
        boolean D = nec.D(Y1);
        String str = TextUtils.isEmpty(Y1.first_name) ? TextUtils.isEmpty(Y1.last_name) ? "" : Y1.last_name : Y1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        bw5 G = bw5.G(lfbVar.w, f73Var, view);
        G.i = (byte) 3;
        G.j = true;
        G.X(new ColorDrawable(brb.v0(brb.h5, f73Var)));
        G.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        G.k(R.drawable.msg_stories_myhide, nd6.a0(null, null, 2131744284, str), new Runnable(this) { // from class: b6a
            public final /* synthetic */ d6a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                t59 t59Var2 = t59Var;
                String str3 = str2;
                TLRPC.User user = Y1;
                ye7 ye7Var = t1;
                d6a d6aVar = this.b;
                switch (b3) {
                    case 0:
                        ye7Var.P1().m0(user.id, true, true);
                        r6a r6aVar2 = d6aVar.b;
                        new d41(r6aVar2, r6aVar2.s).Q(R.raw.ic_ban, 36, nd6.a0(null, null, 2131744285, str3)).j();
                        t59Var2.a(true, r6aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ye7Var.P1().m0(user.id, false, true);
                        r6a r6aVar3 = d6aVar.b;
                        new d41(r6aVar3, r6aVar3.s).Q(R.raw.contact_check, 36, nd6.a0(null, null, 2131744083, str3)).j();
                        t59Var2.a(true, r6aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        G.F();
        G.t();
        final byte b3 = 1;
        G.k(R.drawable.msg_menu_stories, nd6.a0(null, null, 2131744084, str2), new Runnable(this) { // from class: b6a
            public final /* synthetic */ d6a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                t59 t59Var2 = t59Var;
                String str3 = str2;
                TLRPC.User user = Y1;
                ye7 ye7Var = t1;
                d6a d6aVar = this.b;
                switch (b32) {
                    case 0:
                        ye7Var.P1().m0(user.id, true, true);
                        r6a r6aVar2 = d6aVar.b;
                        new d41(r6aVar2, r6aVar2.s).Q(R.raw.ic_ban, 36, nd6.a0(null, null, 2131744285, str3)).j();
                        t59Var2.a(true, r6aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ye7Var.P1().m0(user.id, false, true);
                        r6a r6aVar3 = d6aVar.b;
                        new d41(r6aVar3, r6aVar3.s).Q(R.raw.contact_check, 36, nd6.a0(null, null, 2131744083, str3)).j();
                        t59Var2.a(true, r6aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        G.F();
        G.t();
        final byte b4 = 0;
        G.l(R.drawable.msg_user_remove, new Runnable(this) { // from class: c6a
            public final /* synthetic */ d6a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                t59 t59Var2 = t59Var;
                TLRPC.User user = Y1;
                ye7 ye7Var = t1;
                d6a d6aVar = this.b;
                switch (b5) {
                    case 0:
                        ye7Var.u(user.id);
                        r6a r6aVar2 = d6aVar.b;
                        new d41(r6aVar2, r6aVar2.s).e(true).j();
                        t59Var2.a(true, r6aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ye7Var.P1().m0(user.id, false, true);
                        ye7Var.u5(null, user.id);
                        r6a r6aVar3 = d6aVar.b;
                        new d41(r6aVar3, r6aVar3.s).e(false).j();
                        t59Var2.a(true, r6aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, nd6.M0(2131753653, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        G.k(R.drawable.msg_block, nd6.M0(2131743534, null), new Runnable(this) { // from class: c6a
            public final /* synthetic */ d6a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                t59 t59Var2 = t59Var;
                TLRPC.User user = Y1;
                ye7 ye7Var = t1;
                d6a d6aVar = this.b;
                switch (b52) {
                    case 0:
                        ye7Var.u(user.id);
                        r6a r6aVar2 = d6aVar.b;
                        new d41(r6aVar2, r6aVar2.s).e(true).j();
                        t59Var2.a(true, r6aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ye7Var.P1().m0(user.id, false, true);
                        ye7Var.u5(null, user.id);
                        r6a r6aVar3 = d6aVar.b;
                        new d41(r6aVar3, r6aVar3.s).e(false).j();
                        t59Var2.a(true, r6aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        G.l(R.drawable.msg_user_remove, new hr7(this, Y1, str2, t59Var, storyView, (byte) 20), nd6.M0(2131744309, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = wm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            G.j();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            o57 o57Var = new o57(r6aVar.w, 3, f73Var, r6aVar.getContext(), arrayList);
            o57Var.setOnClickListener(new ey4(this, arrayList, G, (byte) 21));
            G.p(o57Var);
            z = true;
        }
        if (G.y() <= 0 && !z) {
            return false;
        }
        G.a0();
        try {
            r6aVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
