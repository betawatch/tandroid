// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ha7 extends sb9 {
    public final Context c;
    public final /* synthetic */ ja7 d;

    public ha7(ja7 ja7Var, Context context) {
        this.d = ja7Var;
        this.c = context;
    }

    @Override // bc9
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 0) {
            return ((sm6) yc9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // bc9
    public final int b() {
        return this.d.R;
    }

    @Override // bc9
    public final int d(int i) {
        ja7 ja7Var = this.d;
        if (ja7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == ja7Var.I || i == ja7Var.P) {
            return 2;
        }
        if (i == ja7Var.L) {
            return 3;
        }
        if (i == ja7Var.M) {
            return 4;
        }
        if (i == ja7Var.O) {
            return 5;
        }
        if (i == ja7Var.Q) {
            return 6;
        }
        return i == ja7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = yc9Var.f;
        View view = yc9Var.a;
        byte b = 11;
        ja7 ja7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                aub.Z(view, this.c, R.drawable.greydivider_bottom, ctb.b7);
                return;
            }
            if (i7 == 2) {
                mi5 mi5Var = (mi5) view;
                if (i == ja7Var.P) {
                    mi5Var.setTopMargin(9);
                    mi5Var.setPadding(0, 0, 0, gl.M(8.0f));
                    mi5Var.setText(ve6.a0("StatisticOverview", null, 2131744544, new Object[0]));
                    return;
                } else {
                    mi5Var.setTopMargin(11);
                    mi5Var.setPadding(0, 0, 0, 0);
                    mi5Var.setText(ve6.a0("PublicShares", null, 2131746302, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                f6b f6bVar = (f6b) view;
                f6bVar.e(ja7Var.r, false);
                f6bVar.setLayoutParams(new kc9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    f6b f6bVar2 = (f6b) view;
                    f6bVar2.e(ja7Var.s, false);
                    f6bVar2.setLayoutParams(new kc9(-1, -2));
                    return;
                }
                return;
            }
            ia7 ia7Var = (ia7) view;
            TextView[] textViewArr = ia7Var.a;
            TextView[] textViewArr2 = ia7Var.b;
            ja7 ja7Var2 = ia7Var.c;
            s6b s6bVar = ja7Var2.f0;
            a87 a87Var = ja7Var2.n;
            if (s6bVar != null) {
                i3 = s6bVar.d();
                i6 = s6bVar.a();
                i4 = s6bVar.c();
            } else {
                boolean w4 = a87Var.w4();
                TL_stories.StoryItem storyItem = a87Var.l;
                int i8 = w4 ? storyItem.views.views_count : a87Var.k.views;
                int i9 = a87Var.w4() ? storyItem.views.forwards_count : a87Var.k.forwards;
                if (a87Var.w4()) {
                    i5 = storyItem.views.reactions_count;
                } else if (a87Var.k.reactions != null) {
                    i5 = 0;
                    for (int i10 = 0; i10 < a87Var.k.reactions.results.size(); i10++) {
                        i5 += a87Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(gl.p0(i3, 0));
            textViewArr2[0].setText(ve6.M0(2131744542, null));
            textViewArr[1].setText(gl.p0(ja7Var2.V, 0));
            textViewArr2[1].setText(ve6.a0("PublicShares", null, 2131746302, new Object[0]));
            textViewArr[2].setText(gl.p0(i4, 0));
            textViewArr2[2].setText(ve6.a0("Reactions", null, 2131746106, new Object[0]));
            TLRPC.ChatFull chatFull = ja7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i4 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(gl.p0(Math.max(0, i6 - ja7Var2.V), 0));
            textViewArr2[3].setText(ve6.a0("PrivateShares", null, 2131746465, new Object[0]));
            ia7Var.a();
            return;
        }
        sm6 sm6Var = (sm6) view;
        int i11 = ja7Var.J;
        a87 a87Var2 = (i < i11 || i >= ja7Var.K) ? null : (a87) ja7Var.y.get(i - i11);
        TLRPC.Message message = a87Var2.k;
        TL_stories.StoryItem storyItem2 = a87Var2.l;
        long B0 = a87.B0(message);
        if (a87Var2.w4()) {
            TLObject X1 = bh3.D(B0) ? ja7Var.getMessagesController().X1(Long.valueOf(B0)) : ja7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            sm6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? ve6.M0(2131747855, null) : ve6.G(i2, "Views", new Object[0]), i != ja7Var.K - 1);
            xy5 xy5Var = new xy5(this, a87Var2, b);
            sm6Var.r = storyItem2;
            sm6Var.a.setOnClickListener(xy5Var);
            return;
        }
        sm6Var.r = null;
        sm6Var.a.setOnClickListener(null);
        if (!bh3.D(B0)) {
            TLRPC.Chat M0 = ja7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!ae2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", ve6.G(i12, "Members", new Object[0]), ve6.G(a87Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = ve6.G(a87Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                sm6Var.c(chat, null, format, i != ja7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = ja7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        ja7 ja7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ja7Var.getResourceProvider();
                view = new oha(context, (mm9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new ia7(ja7Var, context);
                        view.setLayoutParams(new kc9(-1, -2));
                    } else if (i == 6) {
                        view = new c44(context, 16);
                        view.setLayoutParams(new kc9(-1, 16));
                    } else if (i != 7) {
                        view = new ae6(context, gl.M(40.0f), gl.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                yf0 yf0Var = new yf0(ja7Var.getResourceProvider());
                ja7Var.d0 = yf0Var;
                view = new ga7(this, this.c, i2, yf0Var, ja7Var.getResourceProvider());
            } else {
                mi5 mi5Var = new mi5(this.c, ctb.G6, 16, 11, false, ja7Var.getResourceProvider());
                mi5Var.setHeight(43);
                view = mi5Var;
            }
        } else {
            sm6 sm6Var = new sm6(this.c, 6, 2, false, ja7Var.getResourceProvider());
            sm6Var.setDividerColor(ctb.d7);
            view = sm6Var;
        }
        return new db9(view);
    }
}
