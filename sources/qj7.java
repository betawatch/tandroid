// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qj7 extends on9 {
    public final Context c;
    public final /* synthetic */ sj7 d;

    public qj7(sj7 sj7Var, Context context) {
        this.d = sj7Var;
        this.c = context;
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof qw6) {
            ((qw6) view).a();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        if (qo9Var.f == 0) {
            return ((qw6) qo9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // un9
    public final int b() {
        return this.d.U;
    }

    @Override // un9
    public final int d(int i) {
        sj7 sj7Var = this.d;
        if (sj7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == sj7Var.L || i == sj7Var.S) {
            return 2;
        }
        if (i == sj7Var.O) {
            return 3;
        }
        if (i == sj7Var.P) {
            return 4;
        }
        if (i == sj7Var.R) {
            return 5;
        }
        if (i == sj7Var.T) {
            return 6;
        }
        return i == sj7Var.Q ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = qo9Var.f;
        View view = qo9Var.a;
        sj7 sj7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                hrd.Z(view, this.c, R.drawable.greydivider_bottom, fqd.V6);
                return;
            }
            if (i7 == 2) {
                mr5 mr5Var = (mr5) view;
                if (i == sj7Var.S) {
                    mr5Var.setTopMargin(9);
                    mr5Var.setPadding(0, 0, 0, an.M(8.0f));
                    mr5Var.setText(oo6.a0("StatisticOverview", null, 2131744348, new Object[0]));
                    return;
                } else {
                    mr5Var.setTopMargin(11);
                    mr5Var.setPadding(0, 0, 0, 0);
                    mr5Var.setText(oo6.a0("PublicShares", null, 2131746147, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                qjb qjbVar = (qjb) view;
                qjbVar.e(sj7Var.r, false);
                qjbVar.setLayoutParams(new co9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    qjb qjbVar2 = (qjb) view;
                    qjbVar2.e(sj7Var.s, false);
                    qjbVar2.setLayoutParams(new co9(-1, -2));
                    return;
                }
                return;
            }
            rj7 rj7Var = (rj7) view;
            TextView[] textViewArr = rj7Var.a;
            TextView[] textViewArr2 = rj7Var.b;
            sj7 sj7Var2 = rj7Var.c;
            dkb dkbVar = sj7Var2.i0;
            hh7 hh7Var = sj7Var2.n;
            if (dkbVar != null) {
                i3 = dkbVar.d();
                i4 = dkbVar.a();
                i5 = dkbVar.c();
            } else {
                boolean I4 = hh7Var.I4();
                TL_stories.StoryItem storyItem = hh7Var.l;
                int i8 = I4 ? storyItem.views.views_count : hh7Var.k.views;
                int i9 = hh7Var.I4() ? storyItem.views.forwards_count : hh7Var.k.forwards;
                if (hh7Var.I4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (hh7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < hh7Var.k.reactions.results.size(); i10++) {
                        i6 += hh7Var.k.reactions.results.get(i10).count;
                    }
                } else {
                    i3 = i8;
                    i4 = i9;
                    i5 = 0;
                }
                i3 = i8;
                i5 = i6;
                i4 = i9;
            }
            textViewArr[0].setText(an.p0(i3, 0));
            textViewArr2[0].setText(oo6.M0(2131744346, null));
            textViewArr[1].setText(an.p0(sj7Var2.Y, 0));
            textViewArr2[1].setText(oo6.a0("PublicShares", null, 2131746147, new Object[0]));
            textViewArr[2].setText(an.p0(i5, 0));
            textViewArr2[2].setText(oo6.a0("Reactions", null, 2131745951, new Object[0]));
            TLRPC.ChatFull chatFull = sj7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof z0c) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(an.p0(Math.max(0, i4 - sj7Var2.Y), 0));
            textViewArr2[3].setText(oo6.a0("PrivateShares", null, 2131746310, new Object[0]));
            rj7Var.a();
            return;
        }
        qw6 qw6Var = (qw6) view;
        int i11 = sj7Var.M;
        hh7 hh7Var2 = (i < i11 || i >= sj7Var.N) ? null : (hh7) sj7Var.y.get(i - i11);
        TLRPC.Message message = hh7Var2.k;
        TL_stories.StoryItem storyItem2 = hh7Var2.l;
        long E0 = hh7.E0(message);
        if (hh7Var2.I4()) {
            TLObject b2 = cm3.D(E0) ? sj7Var.getMessagesController().b2(Long.valueOf(E0)) : sj7Var.getMessagesController().O0(Long.valueOf(-E0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            qw6Var.c(b2, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? oo6.M0(2131747701, null) : oo6.G(i2, "Views", new Object[0]), i != sj7Var.N - 1);
            h46 h46Var = new h46(this, hh7Var2, (byte) 14);
            qw6Var.r = storyItem2;
            qw6Var.a.setOnClickListener(h46Var);
            return;
        }
        qw6Var.r = null;
        qw6Var.a.setOnClickListener(null);
        if (!cm3.D(E0)) {
            TLRPC.Chat O0 = sj7Var.getMessagesController().O0(Long.valueOf(-E0));
            if (!xg2.T(O0) || O0.megagroup) {
                int i12 = O0.participants_count;
                chat2 = O0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", oo6.G(i12, "Members", new Object[0]), oo6.G(hh7Var2.k.views, "Views", new Object[0]));
                    chat = O0;
                }
            } else {
                format = oo6.G(hh7Var2.k.views, "Views", new Object[0]);
                chat = O0;
            }
            if (chat == null) {
                qw6Var.c(chat, null, format, i != sj7Var.N - 1);
                return;
            }
            return;
        }
        chat2 = sj7Var.getMessagesController().b2(Long.valueOf(E0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        sj7 sj7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                sj7Var.getResourceProvider();
                view = new iua(context, (dd9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new rj7(sj7Var, context);
                        view.setLayoutParams(new co9(-1, -2));
                    } else if (i == 6) {
                        view = new n94(context, 16);
                        view.setLayoutParams(new co9(-1, 16));
                    } else if (i != 7) {
                        view = new tn6(context, an.M(40.0f), an.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                fi0 fi0Var = new fi0(sj7Var.getResourceProvider());
                sj7Var.g0 = fi0Var;
                view = new pj7(this, this.c, i2, fi0Var, sj7Var.getResourceProvider());
            } else {
                mr5 mr5Var = new mr5(this.c, fqd.A6, 16, 11, false, sj7Var.getResourceProvider());
                mr5Var.setHeight(43);
                view = mr5Var;
            }
        } else {
            qw6 qw6Var = new qw6(6, 2, sj7Var.getResourceProvider(), this.c, false);
            qw6Var.setDividerColor(fqd.X6);
            view = qw6Var;
        }
        return new zm9(view);
    }
}
