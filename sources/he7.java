// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class he7 extends bh9 {
    public final Context c;
    public final /* synthetic */ je7 d;

    public he7(je7 je7Var, Context context) {
        this.d = je7Var;
        this.c = context;
    }

    @Override // gh9
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof fr6) {
            ((fr6) view).a();
        }
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 0) {
            return ((fr6) ci9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // gh9
    public final int b() {
        return this.d.U;
    }

    @Override // gh9
    public final int d(int i) {
        je7 je7Var = this.d;
        if (je7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == je7Var.L || i == je7Var.S) {
            return 2;
        }
        if (i == je7Var.O) {
            return 3;
        }
        if (i == je7Var.P) {
            return 4;
        }
        if (i == je7Var.R) {
            return 5;
        }
        if (i == je7Var.T) {
            return 6;
        }
        return i == je7Var.Q ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        String format;
        bxb bxbVar;
        bxb bxbVar2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = ci9Var.f;
        View view = ci9Var.a;
        je7 je7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                ane.Z(view, this.c, R.drawable.greydivider_bottom, yle.V6);
                return;
            }
            if (i7 == 2) {
                bm5 bm5Var = (bm5) view;
                if (i == je7Var.S) {
                    bm5Var.setTopMargin(9);
                    bm5Var.setPadding(0, 0, 0, nm.M(8.0f));
                    bm5Var.setText(fj6.a0("StatisticOverview", null, 2131744315, new Object[0]));
                    return;
                } else {
                    bm5Var.setTopMargin(11);
                    bm5Var.setPadding(0, 0, 0, 0);
                    bm5Var.setText(fj6.a0("PublicShares", null, 2131746114, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                dbb dbbVar = (dbb) view;
                dbbVar.e(je7Var.r, false);
                dbbVar.setLayoutParams(new oh9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    dbb dbbVar2 = (dbb) view;
                    dbbVar2.e(je7Var.s, false);
                    dbbVar2.setLayoutParams(new oh9(-1, -2));
                    return;
                }
                return;
            }
            ie7 ie7Var = (ie7) view;
            TextView[] textViewArr = ie7Var.a;
            TextView[] textViewArr2 = ie7Var.b;
            je7 je7Var2 = ie7Var.c;
            qbb qbbVar = je7Var2.i0;
            dc7 dc7Var = je7Var2.n;
            if (qbbVar != null) {
                i3 = qbbVar.d();
                i4 = qbbVar.a();
                i5 = qbbVar.c();
            } else {
                boolean K4 = dc7Var.K4();
                TL_stories.StoryItem storyItem = dc7Var.l;
                int i8 = K4 ? storyItem.views.views_count : dc7Var.k.views;
                int i9 = dc7Var.K4() ? storyItem.views.forwards_count : dc7Var.k.forwards;
                if (dc7Var.K4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (dc7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < dc7Var.k.reactions.results.size(); i10++) {
                        i6 += dc7Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(nm.p0(i3, 0));
            textViewArr2[0].setText(fj6.M0(2131744313, null));
            textViewArr[1].setText(nm.p0(je7Var2.Y, 0));
            textViewArr2[1].setText(fj6.a0("PublicShares", null, 2131746114, new Object[0]));
            textViewArr[2].setText(nm.p0(i5, 0));
            textViewArr2[2].setText(fj6.a0("Reactions", null, 2131745918, new Object[0]));
            dxb dxbVar = je7Var2.a;
            if (dxbVar != null && (dxbVar.available_reactions instanceof azb) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(nm.p0(Math.max(0, i4 - je7Var2.Y), 0));
            textViewArr2[3].setText(fj6.a0("PrivateShares", null, 2131746277, new Object[0]));
            ie7Var.a();
            return;
        }
        fr6 fr6Var = (fr6) view;
        int i11 = je7Var.M;
        dc7 dc7Var2 = (i < i11 || i >= je7Var.N) ? null : (dc7) je7Var.y.get(i - i11);
        TLRPC.Message message = dc7Var2.k;
        TL_stories.StoryItem storyItem2 = dc7Var2.l;
        long E0 = dc7.E0(message);
        if (dc7Var2.K4()) {
            TLObject b2 = gj3.D(E0) ? je7Var.getMessagesController().b2(Long.valueOf(E0)) : je7Var.getMessagesController().O0(Long.valueOf(-E0));
            vuc vucVar = storyItem2.views;
            fr6Var.c(b2, null, (vucVar == null || (i2 = vucVar.views_count) == 0) ? fj6.M0(2131747668, null) : fj6.G(i2, "Views", new Object[0]), i != je7Var.N - 1);
            wy5 wy5Var = new wy5(this, dc7Var2, (byte) 14);
            fr6Var.r = storyItem2;
            fr6Var.a.setOnClickListener(wy5Var);
            return;
        }
        fr6Var.r = null;
        fr6Var.a.setOnClickListener(null);
        if (!gj3.D(E0)) {
            bxb O0 = je7Var.getMessagesController().O0(Long.valueOf(-E0));
            if (!qe2.T(O0) || O0.megagroup) {
                int i12 = O0.participants_count;
                bxbVar2 = O0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", fj6.G(i12, "Members", new Object[0]), fj6.G(dc7Var2.k.views, "Views", new Object[0]));
                    bxbVar = O0;
                }
            } else {
                format = fj6.G(dc7Var2.k.views, "Views", new Object[0]);
                bxbVar = O0;
            }
            if (bxbVar == null) {
                fr6Var.c(bxbVar, null, format, i != je7Var.N - 1);
                return;
            }
            return;
        }
        bxbVar2 = je7Var.getMessagesController().b2(Long.valueOf(E0));
        format = null;
        bxbVar = bxbVar2;
        if (bxbVar == null) {
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        je7 je7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                je7Var.getResourceProvider();
                view = new tma(context, (y69) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new ie7(je7Var, context);
                        view.setLayoutParams(new oh9(-1, -2));
                    } else if (i == 6) {
                        view = new z54(context, 16);
                        view.setLayoutParams(new oh9(-1, 16));
                    } else if (i != 7) {
                        view = new th6(context, nm.M(40.0f), nm.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                mh0 mh0Var = new mh0(je7Var.getResourceProvider());
                je7Var.g0 = mh0Var;
                view = new ge7(this, this.c, i2, mh0Var, je7Var.getResourceProvider());
            } else {
                bm5 bm5Var = new bm5(this.c, yle.A6, 16, 11, false, je7Var.getResourceProvider());
                bm5Var.setHeight(43);
                view = bm5Var;
            }
        } else {
            fr6 fr6Var = new fr6(6, 2, je7Var.getResourceProvider(), this.c, false);
            fr6Var.setDividerColor(yle.X6);
            view = fr6Var;
        }
        return new mg9(view);
    }
}
