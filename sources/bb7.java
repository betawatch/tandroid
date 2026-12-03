// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class bb7 extends lc9 {
    public final Context c;
    public final /* synthetic */ db7 d;

    public bb7(db7 db7Var, Context context) {
        this.d = db7Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
            return ((mn6) pd9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // sc9
    public final int b() {
        return this.d.R;
    }

    @Override // sc9
    public final int d(int i) {
        db7 db7Var = this.d;
        if (db7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == db7Var.I || i == db7Var.P) {
            return 2;
        }
        if (i == db7Var.L) {
            return 3;
        }
        if (i == db7Var.M) {
            return 4;
        }
        if (i == db7Var.O) {
            return 5;
        }
        if (i == db7Var.Q) {
            return 6;
        }
        return i == db7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = pd9Var.f;
        View view = pd9Var.a;
        byte b = 11;
        db7 db7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                uub.Z(view, this.c, R.drawable.greydivider_bottom, wtb.b7);
                return;
            }
            if (i7 == 2) {
                hj5 hj5Var = (hj5) view;
                if (i == db7Var.P) {
                    hj5Var.setTopMargin(9);
                    hj5Var.setPadding(0, 0, 0, pl.M(8.0f));
                    hj5Var.setText(qf6.a0("StatisticOverview", null, 2131744536, new Object[0]));
                    return;
                } else {
                    hj5Var.setTopMargin(11);
                    hj5Var.setPadding(0, 0, 0, 0);
                    hj5Var.setText(qf6.a0("PublicShares", null, 2131746297, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                z6b z6bVar = (z6b) view;
                z6bVar.e(db7Var.r, false);
                z6bVar.setLayoutParams(new bd9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    z6b z6bVar2 = (z6b) view;
                    z6bVar2.e(db7Var.s, false);
                    z6bVar2.setLayoutParams(new bd9(-1, -2));
                    return;
                }
                return;
            }
            cb7 cb7Var = (cb7) view;
            TextView[] textViewArr = cb7Var.a;
            TextView[] textViewArr2 = cb7Var.b;
            db7 db7Var2 = cb7Var.c;
            m7b m7bVar = db7Var2.f0;
            u87 u87Var = db7Var2.n;
            if (m7bVar != null) {
                i3 = m7bVar.d();
                i6 = m7bVar.a();
                i4 = m7bVar.c();
            } else {
                boolean x4 = u87Var.x4();
                TL_stories.StoryItem storyItem = u87Var.l;
                int i8 = x4 ? storyItem.views.views_count : u87Var.k.views;
                int i9 = u87Var.x4() ? storyItem.views.forwards_count : u87Var.k.forwards;
                if (u87Var.x4()) {
                    i5 = storyItem.views.reactions_count;
                } else if (u87Var.k.reactions != null) {
                    i5 = 0;
                    for (int i10 = 0; i10 < u87Var.k.reactions.results.size(); i10++) {
                        i5 += u87Var.k.reactions.results.get(i10).count;
                    }
                } else {
                    i3 = i8;
                    i4 = 0;
                    i6 = i9;
                }
                i3 = i8;
                i4 = i5;
                i6 = i9;
            }
            textViewArr[0].setText(pl.p0(i3, 0));
            textViewArr2[0].setText(qf6.M0(2131744534, null));
            textViewArr[1].setText(pl.p0(db7Var2.V, 0));
            textViewArr2[1].setText(qf6.a0("PublicShares", null, 2131746297, new Object[0]));
            textViewArr[2].setText(pl.p0(i4, 0));
            textViewArr2[2].setText(qf6.a0("Reactions", null, 2131746101, new Object[0]));
            TLRPC.ChatFull chatFull = db7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i4 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(pl.p0(Math.max(0, i6 - db7Var2.V), 0));
            textViewArr2[3].setText(qf6.a0("PrivateShares", null, 2131746460, new Object[0]));
            cb7Var.a();
            return;
        }
        mn6 mn6Var = (mn6) view;
        int i11 = db7Var.J;
        u87 u87Var2 = (i < i11 || i >= db7Var.K) ? null : (u87) db7Var.y.get(i - i11);
        TLRPC.Message message = u87Var2.k;
        TL_stories.StoryItem storyItem2 = u87Var2.l;
        long B0 = u87.B0(message);
        if (u87Var2.x4()) {
            TLObject X1 = vh3.D(B0) ? db7Var.getMessagesController().X1(Long.valueOf(B0)) : db7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            mn6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? qf6.M0(2131747850, null) : qf6.G(i2, "Views", new Object[0]), i != db7Var.K - 1);
            sz5 sz5Var = new sz5(this, u87Var2, b);
            mn6Var.r = storyItem2;
            mn6Var.a.setOnClickListener(sz5Var);
            return;
        }
        mn6Var.r = null;
        mn6Var.a.setOnClickListener(null);
        if (!vh3.D(B0)) {
            TLRPC.Chat M0 = db7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!oe2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", qf6.G(i12, "Members", new Object[0]), qf6.G(u87Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = qf6.G(u87Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                mn6Var.c(chat, null, format, i != db7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = db7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        db7 db7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                db7Var.getResourceProvider();
                view = new fia(context, (ep9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new cb7(db7Var, context);
                        view.setLayoutParams(new bd9(-1, -2));
                    } else if (i == 6) {
                        view = new x44(context, 16);
                        view.setLayoutParams(new bd9(-1, 16));
                    } else if (i != 7) {
                        view = new ve6(context, pl.M(40.0f), pl.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                mg0 mg0Var = new mg0(db7Var.getResourceProvider());
                db7Var.d0 = mg0Var;
                view = new ab7(this, this.c, i2, mg0Var, db7Var.getResourceProvider());
            } else {
                hj5 hj5Var = new hj5(this.c, wtb.G6, 16, 11, false, db7Var.getResourceProvider());
                hj5Var.setHeight(43);
                view = hj5Var;
            }
        } else {
            mn6 mn6Var = new mn6(this.c, 6, 2, false, db7Var.getResourceProvider());
            mn6Var.setDividerColor(wtb.d7);
            view = mn6Var;
        }
        return new wb9(view);
    }
}
