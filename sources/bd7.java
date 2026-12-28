// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bd7 extends jf9 {
    public final Context c;
    public final /* synthetic */ dd7 d;

    public bd7(dd7 dd7Var, Context context) {
        this.d = dd7Var;
        this.c = context;
    }

    @Override // of9
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof kq6) {
            ((kq6) view).a();
        }
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 0) {
            return ((kq6) kg9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // of9
    public final int b() {
        return this.d.U;
    }

    @Override // of9
    public final int d(int i) {
        dd7 dd7Var = this.d;
        if (dd7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == dd7Var.L || i == dd7Var.S) {
            return 2;
        }
        if (i == dd7Var.O) {
            return 3;
        }
        if (i == dd7Var.P) {
            return 4;
        }
        if (i == dd7Var.R) {
            return 5;
        }
        if (i == dd7Var.T) {
            return 6;
        }
        return i == dd7Var.Q ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        String format;
        tub tubVar;
        tub tubVar2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = kg9Var.f;
        View view = kg9Var.a;
        dd7 dd7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                cke.Z(view, this.c, R.drawable.greydivider_bottom, aje.V6);
                return;
            }
            if (i7 == 2) {
                zl5 zl5Var = (zl5) view;
                if (i == dd7Var.S) {
                    zl5Var.setTopMargin(9);
                    zl5Var.setPadding(0, 0, 0, nm.M(8.0f));
                    zl5Var.setText(ki6.a0("StatisticOverview", null, 2131744348, new Object[0]));
                    return;
                } else {
                    zl5Var.setTopMargin(11);
                    zl5Var.setPadding(0, 0, 0, 0);
                    zl5Var.setText(ki6.a0("PublicShares", null, 2131746147, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                k9b k9bVar = (k9b) view;
                k9bVar.e(dd7Var.r, false);
                k9bVar.setLayoutParams(new wf9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    k9b k9bVar2 = (k9b) view;
                    k9bVar2.e(dd7Var.s, false);
                    k9bVar2.setLayoutParams(new wf9(-1, -2));
                    return;
                }
                return;
            }
            cd7 cd7Var = (cd7) view;
            TextView[] textViewArr = cd7Var.a;
            TextView[] textViewArr2 = cd7Var.b;
            dd7 dd7Var2 = cd7Var.c;
            x9b x9bVar = dd7Var2.i0;
            xa7 xa7Var = dd7Var2.n;
            if (x9bVar != null) {
                i3 = x9bVar.d();
                i4 = x9bVar.a();
                i5 = x9bVar.c();
            } else {
                boolean J4 = xa7Var.J4();
                TL_stories.StoryItem storyItem = xa7Var.l;
                int i8 = J4 ? storyItem.views.views_count : xa7Var.k.views;
                int i9 = xa7Var.J4() ? storyItem.views.forwards_count : xa7Var.k.forwards;
                if (xa7Var.J4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (xa7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < xa7Var.k.reactions.results.size(); i10++) {
                        i6 += xa7Var.k.reactions.results.get(i10).count;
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
            textViewArr2[0].setText(ki6.M0(2131744346, null));
            textViewArr[1].setText(nm.p0(dd7Var2.Y, 0));
            textViewArr2[1].setText(ki6.a0("PublicShares", null, 2131746147, new Object[0]));
            textViewArr[2].setText(nm.p0(i5, 0));
            textViewArr2[2].setText(ki6.a0("Reactions", null, 2131745951, new Object[0]));
            vub vubVar = dd7Var2.a;
            if (vubVar != null && (vubVar.available_reactions instanceof swb) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(nm.p0(Math.max(0, i4 - dd7Var2.Y), 0));
            textViewArr2[3].setText(ki6.a0("PrivateShares", null, 2131746310, new Object[0]));
            cd7Var.a();
            return;
        }
        kq6 kq6Var = (kq6) view;
        int i11 = dd7Var.M;
        xa7 xa7Var2 = (i < i11 || i >= dd7Var.N) ? null : (xa7) dd7Var.y.get(i - i11);
        TLRPC.Message message = xa7Var2.k;
        TL_stories.StoryItem storyItem2 = xa7Var2.l;
        long E0 = xa7.E0(message);
        if (xa7Var2.J4()) {
            TLObject b2 = fj3.D(E0) ? dd7Var.getMessagesController().b2(Long.valueOf(E0)) : dd7Var.getMessagesController().O0(Long.valueOf(-E0));
            dsc dscVar = storyItem2.views;
            kq6Var.c(b2, null, (dscVar == null || (i2 = dscVar.views_count) == 0) ? ki6.M0(2131747701, null) : ki6.G(i2, "Views", new Object[0]), i != dd7Var.N - 1);
            vy5 vy5Var = new vy5(this, xa7Var2, (byte) 14);
            kq6Var.r = storyItem2;
            kq6Var.a.setOnClickListener(vy5Var);
            return;
        }
        kq6Var.r = null;
        kq6Var.a.setOnClickListener(null);
        if (!fj3.D(E0)) {
            tub O0 = dd7Var.getMessagesController().O0(Long.valueOf(-E0));
            if (!pe2.T(O0) || O0.megagroup) {
                int i12 = O0.participants_count;
                tubVar2 = O0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", ki6.G(i12, "Members", new Object[0]), ki6.G(xa7Var2.k.views, "Views", new Object[0]));
                    tubVar = O0;
                }
            } else {
                format = ki6.G(xa7Var2.k.views, "Views", new Object[0]);
                tubVar = O0;
            }
            if (tubVar == null) {
                kq6Var.c(tubVar, null, format, i != dd7Var.N - 1);
                return;
            }
            return;
        }
        tubVar2 = dd7Var.getMessagesController().b2(Long.valueOf(E0));
        format = null;
        tubVar = tubVar2;
        if (tubVar == null) {
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        dd7 dd7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                dd7Var.getResourceProvider();
                view = new yka(context, (g59) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new cd7(dd7Var, context);
                        view.setLayoutParams(new wf9(-1, -2));
                    } else if (i == 6) {
                        view = new y54(context, 16);
                        view.setLayoutParams(new wf9(-1, 16));
                    } else if (i != 7) {
                        view = new ph6(context, nm.M(40.0f), nm.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                mh0 mh0Var = new mh0(dd7Var.getResourceProvider());
                dd7Var.g0 = mh0Var;
                view = new ad7(this, this.c, i2, mh0Var, dd7Var.getResourceProvider());
            } else {
                zl5 zl5Var = new zl5(this.c, aje.A6, 16, 11, false, dd7Var.getResourceProvider());
                zl5Var.setHeight(43);
                view = zl5Var;
            }
        } else {
            kq6 kq6Var = new kq6(6, 2, dd7Var.getResourceProvider(), this.c, false);
            kq6Var.setDividerColor(aje.X6);
            view = kq6Var;
        }
        return new ue9(view);
    }
}
