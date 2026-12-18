// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cj7 extends an9 {
    public final Context c;
    public final /* synthetic */ ej7 d;

    public cj7(ej7 ej7Var, Context context) {
        this.d = ej7Var;
        this.c = context;
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 0) {
            return ((ov6) co9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // gn9
    public final int b() {
        return this.d.U;
    }

    @Override // gn9
    public final int d(int i) {
        ej7 ej7Var = this.d;
        if (ej7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == ej7Var.L || i == ej7Var.S) {
            return 2;
        }
        if (i == ej7Var.O) {
            return 3;
        }
        if (i == ej7Var.P) {
            return 4;
        }
        if (i == ej7Var.R) {
            return 5;
        }
        if (i == ej7Var.T) {
            return 6;
        }
        return i == ej7Var.Q ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = co9Var.f;
        View view = co9Var.a;
        ej7 ej7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                m7c.Z(view, this.c, R.drawable.greydivider_bottom, j6c.V6);
                return;
            }
            if (i7 == 2) {
                qq5 qq5Var = (qq5) view;
                if (i == ej7Var.S) {
                    qq5Var.setTopMargin(9);
                    qq5Var.setPadding(0, 0, 0, cm.M(8.0f));
                    qq5Var.setText(on6.a0("StatisticOverview", null, 2131744419, new Object[0]));
                    return;
                } else {
                    qq5Var.setTopMargin(11);
                    qq5Var.setPadding(0, 0, 0, 0);
                    qq5Var.setText(on6.a0("PublicShares", null, 2131746189, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                yib yibVar = (yib) view;
                yibVar.e(ej7Var.r, false);
                yibVar.setLayoutParams(new on9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    yib yibVar2 = (yib) view;
                    yibVar2.e(ej7Var.s, false);
                    yibVar2.setLayoutParams(new on9(-1, -2));
                    return;
                }
                return;
            }
            dj7 dj7Var = (dj7) view;
            TextView[] textViewArr = dj7Var.a;
            TextView[] textViewArr2 = dj7Var.b;
            ej7 ej7Var2 = dj7Var.c;
            ljb ljbVar = ej7Var2.i0;
            ug7 ug7Var = ej7Var2.n;
            if (ljbVar != null) {
                i3 = ljbVar.d();
                i4 = ljbVar.a();
                i5 = ljbVar.c();
            } else {
                boolean B4 = ug7Var.B4();
                TL_stories.StoryItem storyItem = ug7Var.l;
                int i8 = B4 ? storyItem.views.views_count : ug7Var.k.views;
                int i9 = ug7Var.B4() ? storyItem.views.forwards_count : ug7Var.k.forwards;
                if (ug7Var.B4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (ug7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < ug7Var.k.reactions.results.size(); i10++) {
                        i6 += ug7Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(cm.p0(i3, 0));
            textViewArr2[0].setText(on6.M0(2131744417, null));
            textViewArr[1].setText(cm.p0(ej7Var2.Y, 0));
            textViewArr2[1].setText(on6.a0("PublicShares", null, 2131746189, new Object[0]));
            textViewArr[2].setText(cm.p0(i5, 0));
            textViewArr2[2].setText(on6.a0("Reactions", null, 2131745993, new Object[0]));
            TLRPC.ChatFull chatFull = ej7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(cm.p0(Math.max(0, i4 - ej7Var2.Y), 0));
            textViewArr2[3].setText(on6.a0("PrivateShares", null, 2131746352, new Object[0]));
            dj7Var.a();
            return;
        }
        ov6 ov6Var = (ov6) view;
        int i11 = ej7Var.M;
        ug7 ug7Var2 = (i < i11 || i >= ej7Var.N) ? null : (ug7) ej7Var.y.get(i - i11);
        TLRPC.Message message = ug7Var2.k;
        TL_stories.StoryItem storyItem2 = ug7Var2.l;
        long B0 = ug7.B0(message);
        if (ug7Var2.B4()) {
            TLObject X1 = gl3.D(B0) ? ej7Var.getMessagesController().X1(Long.valueOf(B0)) : ej7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            ov6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? on6.M0(2131747742, null) : on6.G(i2, "Views", new Object[0]), i != ej7Var.N - 1);
            k36 k36Var = new k36(this, ug7Var2, (byte) 14);
            ov6Var.r = storyItem2;
            ov6Var.a.setOnClickListener(k36Var);
            return;
        }
        ov6Var.r = null;
        ov6Var.a.setOnClickListener(null);
        if (!gl3.D(B0)) {
            TLRPC.Chat M0 = ej7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!dg2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", on6.G(i12, "Members", new Object[0]), on6.G(ug7Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = on6.G(ug7Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                ov6Var.c(chat, null, format, i != ej7Var.N - 1);
                return;
            }
            return;
        }
        chat2 = ej7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        ej7 ej7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ej7Var.getResourceProvider();
                view = new aua(context, (le9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new dj7(ej7Var, context);
                        view.setLayoutParams(new on9(-1, -2));
                    } else if (i == 6) {
                        view = new n84(context, 16);
                        view.setLayoutParams(new on9(-1, 16));
                    } else if (i != 7) {
                        view = new tm6(context, cm.M(40.0f), cm.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                hh0 hh0Var = new hh0(ej7Var.getResourceProvider());
                ej7Var.g0 = hh0Var;
                view = new bj7(this, this.c, i2, hh0Var, ej7Var.getResourceProvider());
            } else {
                qq5 qq5Var = new qq5(this.c, j6c.A6, 16, 11, false, ej7Var.getResourceProvider());
                qq5Var.setHeight(43);
                view = qq5Var;
            }
        } else {
            ov6 ov6Var = new ov6(this.c, 6, 2, false, ej7Var.getResourceProvider());
            ov6Var.setDividerColor(j6c.X6);
            view = ov6Var;
        }
        return new lm9(view);
    }
}
