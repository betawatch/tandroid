// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ne7 extends ai9 {
    public final Context c;
    public final /* synthetic */ pe7 d;

    public ne7(pe7 pe7Var, Context context) {
        this.d = pe7Var;
        this.c = context;
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 0) {
            return ((xq6) cj9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // gi9
    public final int b() {
        return this.d.R;
    }

    @Override // gi9
    public final int d(int i) {
        pe7 pe7Var = this.d;
        if (pe7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == pe7Var.I || i == pe7Var.P) {
            return 2;
        }
        if (i == pe7Var.L) {
            return 3;
        }
        if (i == pe7Var.M) {
            return 4;
        }
        if (i == pe7Var.O) {
            return 5;
        }
        if (i == pe7Var.Q) {
            return 6;
        }
        return i == pe7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = cj9Var.f;
        View view = cj9Var.a;
        pe7 pe7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                r1c.Z(view, this.c, R.drawable.greydivider_bottom, p0c.V6);
                return;
            }
            if (i7 == 2) {
                jm5 jm5Var = (jm5) view;
                if (i == pe7Var.P) {
                    jm5Var.setTopMargin(9);
                    jm5Var.setPadding(0, 0, 0, bm.M(8.0f));
                    jm5Var.setText(wi6.a0("StatisticOverview", null, 2131744376, new Object[0]));
                    return;
                } else {
                    jm5Var.setTopMargin(11);
                    jm5Var.setPadding(0, 0, 0, 0);
                    jm5Var.setText(wi6.a0("PublicShares", null, 2131746175, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                zcb zcbVar = (zcb) view;
                zcbVar.e(pe7Var.r, false);
                zcbVar.setLayoutParams(new oi9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    zcb zcbVar2 = (zcb) view;
                    zcbVar2.e(pe7Var.s, false);
                    zcbVar2.setLayoutParams(new oi9(-1, -2));
                    return;
                }
                return;
            }
            oe7 oe7Var = (oe7) view;
            TextView[] textViewArr = oe7Var.a;
            TextView[] textViewArr2 = oe7Var.b;
            pe7 pe7Var2 = oe7Var.c;
            mdb mdbVar = pe7Var2.f0;
            fc7 fc7Var = pe7Var2.n;
            if (mdbVar != null) {
                i3 = mdbVar.d();
                i4 = mdbVar.a();
                i5 = mdbVar.c();
            } else {
                boolean G4 = fc7Var.G4();
                TL_stories.StoryItem storyItem = fc7Var.l;
                int i8 = G4 ? storyItem.views.views_count : fc7Var.k.views;
                int i9 = fc7Var.G4() ? storyItem.views.forwards_count : fc7Var.k.forwards;
                if (fc7Var.G4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (fc7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < fc7Var.k.reactions.results.size(); i10++) {
                        i6 += fc7Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(bm.p0(i3, 0));
            textViewArr2[0].setText(wi6.M0(2131744374, null));
            textViewArr[1].setText(bm.p0(pe7Var2.V, 0));
            textViewArr2[1].setText(wi6.a0("PublicShares", null, 2131746175, new Object[0]));
            textViewArr[2].setText(bm.p0(i5, 0));
            textViewArr2[2].setText(wi6.a0("Reactions", null, 2131745979, new Object[0]));
            TLRPC.ChatFull chatFull = pe7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(bm.p0(Math.max(0, i4 - pe7Var2.V), 0));
            textViewArr2[3].setText(wi6.a0("PrivateShares", null, 2131746338, new Object[0]));
            oe7Var.a();
            return;
        }
        xq6 xq6Var = (xq6) view;
        int i11 = pe7Var.J;
        fc7 fc7Var2 = (i < i11 || i >= pe7Var.K) ? null : (fc7) pe7Var.y.get(i - i11);
        TLRPC.Message message = fc7Var2.k;
        TL_stories.StoryItem storyItem2 = fc7Var2.l;
        long E0 = fc7.E0(message);
        if (fc7Var2.G4()) {
            TLObject Z1 = qi3.D(E0) ? pe7Var.getMessagesController().Z1(Long.valueOf(E0)) : pe7Var.getMessagesController().M0(Long.valueOf(-E0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            xq6Var.c(Z1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? wi6.M0(2131747729, null) : wi6.G(i2, "Views", new Object[0]), i != pe7Var.K - 1);
            sy5 sy5Var = new sy5(this, fc7Var2, (byte) 14);
            xq6Var.r = storyItem2;
            xq6Var.a.setOnClickListener(sy5Var);
            return;
        }
        xq6Var.r = null;
        xq6Var.a.setOnClickListener(null);
        if (!qi3.D(E0)) {
            TLRPC.Chat M0 = pe7Var.getMessagesController().M0(Long.valueOf(-E0));
            if (!bf2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", wi6.G(i12, "Members", new Object[0]), wi6.G(fc7Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = wi6.G(fc7Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                xq6Var.c(chat, null, format, i != pe7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = pe7Var.getMessagesController().Z1(Long.valueOf(E0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        pe7 pe7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                pe7Var.getResourceProvider();
                view = new aoa(context, (nu9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new oe7(pe7Var, context);
                        view.setLayoutParams(new oi9(-1, -2));
                    } else if (i == 6) {
                        view = new s54(context, 16);
                        view.setLayoutParams(new oi9(-1, 16));
                    } else if (i != 7) {
                        view = new bi6(context, bm.M(40.0f), bm.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                wg0 wg0Var = new wg0(pe7Var.getResourceProvider());
                pe7Var.d0 = wg0Var;
                view = new me7(this, this.c, i2, wg0Var, pe7Var.getResourceProvider());
            } else {
                jm5 jm5Var = new jm5(this.c, p0c.A6, 16, 11, false, pe7Var.getResourceProvider());
                jm5Var.setHeight(43);
                view = jm5Var;
            }
        } else {
            xq6 xq6Var = new xq6(6, 2, pe7Var.getResourceProvider(), this.c, false);
            xq6Var.setDividerColor(p0c.X6);
            view = xq6Var;
        }
        return new lh9(view);
    }
}
