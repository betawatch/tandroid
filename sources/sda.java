// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class sda extends bh9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ wda d;

    public sda(wda wdaVar) {
        this.d = wdaVar;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        wda wdaVar = this.d;
        vda vdaVar = wdaVar.I;
        int i = 0;
        if (wdaVar.U) {
            arrayList.add(new pda(0));
            arrayList.add(new pda(6));
        } else {
            arrayList.add(new pda(0));
            if (vdaVar != null) {
                kda kdaVar = vdaVar.s;
                boolean z = vdaVar.j;
                if (vdaVar.b() <= 0 && (z || (!vdaVar.e && !vdaVar.m))) {
                    if (!TextUtils.isEmpty(kdaVar.c)) {
                        arrayList.add(new pda(7));
                    } else if (z) {
                        arrayList.add(new pda(5));
                    } else if (vdaVar.a <= 0) {
                        arrayList.add(new pda(5));
                    } else if (kdaVar.b) {
                        arrayList.add(new pda(8));
                    } else {
                        arrayList.add(new pda(10));
                    }
                }
            }
            if (vdaVar != null) {
                ArrayList arrayList2 = vdaVar.g;
                ArrayList arrayList3 = vdaVar.i;
                if (vdaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new pda((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new pda((ruc) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (vdaVar != null) {
                if (vdaVar.e || vdaVar.m) {
                    if (vdaVar.b() <= 0) {
                        arrayList.add(new pda(6));
                    } else {
                        arrayList.add(new pda(4));
                    }
                } else if (vdaVar.k) {
                    arrayList.add(new pda(11));
                } else {
                    kda kdaVar2 = vdaVar.s;
                    if (vdaVar.b() < vdaVar.a && TextUtils.isEmpty(kdaVar2.c) && !kdaVar2.b) {
                        arrayList.add(new pda(12));
                    }
                }
            }
        }
        arrayList.add(new pda(9));
        f();
    }

    @Override // gh9
    public final int b() {
        return this.c.size();
    }

    @Override // gh9
    public final int d(int i) {
        return ((pda) this.c.get(i)).a;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        ukc ukcVar;
        TLRPC.Message message;
        long j;
        bxb bxbVar;
        k2d k2dVar;
        String str;
        long j2;
        boolean z;
        float f;
        byte b;
        String str2;
        TLRPC.Message message2;
        if (ci9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            pda pdaVar = (pda) arrayList.get(i);
            ld9 ld9Var = (ld9) ci9Var.a;
            ruc rucVar = pdaVar.b;
            TL_stories.StoryReaction storyReaction = pdaVar.c;
            if (rucVar != null) {
                if (rucVar instanceof uuc) {
                    ukcVar = rucVar.peer_id;
                } else if (!(rucVar instanceof tuc) || (message2 = rucVar.message) == null) {
                    ukcVar = new llc();
                    ukcVar.user_id = rucVar.user_id;
                } else {
                    ukcVar = message2.peer_id;
                }
            } else if (storyReaction != null) {
                ukcVar = storyReaction.peer_id;
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicForward) && (message = storyReaction.message) != null) {
                    ukcVar = message.peer_id;
                }
            } else {
                ukcVar = null;
            }
            long n = gj3.n(ukcVar);
            wda wdaVar = this.d;
            int i2 = wdaVar.w;
            if (n >= 0) {
                k2dVar = mk7.w1(i2).b2(Long.valueOf(n));
                j = n;
                bxbVar = null;
            } else {
                bxb O0 = mk7.w1(i2).O0(Long.valueOf(-n));
                j = n;
                bxbVar = O0;
                k2dVar = null;
            }
            boolean remove = wdaVar.J.p.remove(Long.valueOf(j));
            if (rucVar == null) {
                TLRPC.Reaction reaction = null;
                k2d k2dVar2 = k2dVar;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = af9.e(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        ld9Var.c(k2dVar2, bxbVar, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        ld9Var.c(k2dVar2, bxbVar, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        cea ceaVar = wdaVar.H;
                        ld9Var.c(k2dVar2, bxbVar, null, false, j3, ceaVar == null ? null : ceaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((pda) arrayList.get(i + 1)).a : (byte) -1;
                    ld9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    ld9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = rucVar.reaction;
            if (reaction3 == null || (str2 = af9.e(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (rucVar instanceof uuc) {
                f = 1.0f;
                b = 11;
                ld9Var.c(k2dVar, null, null, z, 0L, rucVar.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                k2d k2dVar3 = k2dVar;
                if (rucVar instanceof tuc) {
                    long j4 = rucVar.message != null ? r8.date : j2;
                    cea ceaVar2 = wdaVar.H;
                    ld9Var.c(k2dVar3, null, null, z, j4, ceaVar2 == null ? null : ceaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = rucVar.reaction;
                    }
                    ld9Var.c(k2dVar3, null, reaction4, z, rucVar.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((pda) arrayList.get(i + 1)).a : (byte) -1;
            ld9Var.a = b3 == 1 || b3 == b || b3 == 12;
            ld9Var.a(false, wdaVar.b(rucVar) ? f : 0.5f);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        wda wdaVar = this.d;
        int i2 = wdaVar.w;
        y73 y73Var = wdaVar.s;
        byte b = 17;
        byte b2 = 1;
        byte b3 = 0;
        switch (i) {
            case 0:
                view = new qda(this, wdaVar.getContext(), b3);
                break;
            case 1:
                gd7 gd7Var = ld9.L;
                view = new rda(i2, y73Var, this, wdaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new qda(this, wdaVar.getContext(), b2);
                break;
            case 3:
                view = new to4(wdaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                lp4 lp4Var = new lp4(wdaVar.getContext(), y73Var);
                lp4Var.setIsSingleCell(true);
                lp4Var.setViewType(28);
                lp4Var.x = false;
                view = lp4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                p42 p42Var = new p42(wdaVar.J.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, y73Var, this, wdaVar.getContext());
                qza qzaVar = p42Var.d;
                if (i == 7) {
                    qzaVar.setVisibility(8);
                    p42Var.setSubtitle(fj6.M0(2131747703, null));
                } else if (i == 8) {
                    qzaVar.setVisibility(8);
                    p42Var.setSubtitle(fj6.M0(2131747758, null));
                } else if (i == 10) {
                    qzaVar.setVisibility(0);
                    qzaVar.setText(fj6.M0(2131745085, null));
                    p42Var.setSubtitle(fj6.M0(2131745087, null));
                } else if (wdaVar.J.j) {
                    qzaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) nm.X2(fj6.M0(2131750794, null)));
                    boolean R3 = mk7.w1(i2).R3();
                    od6 od6Var = p42Var.e;
                    if (!R3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) nm.S2(fj6.M0(2131750793, null), -1, 0, new l8a(wdaVar, (byte) 8), null));
                        String M0 = fj6.M0(2131748646, null);
                        l8a l8aVar = new l8a(wdaVar, (byte) 8);
                        ((LinearLayout.LayoutParams) od6Var.getLayoutParams()).topMargin = nm.M(12.0f);
                        TextView textView = new TextView(p42Var.getContext());
                        textView.setText(M0);
                        int i3 = yle.Bi;
                        ule uleVar = p42Var.n;
                        ane.X(textView, i3, uleVar);
                        textView.setPadding(nm.M(45.0f), nm.M(12.0f), nm.M(45.0f), nm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(nm.o());
                        textView.setTextSize(1, 15.0f);
                        sn8 sn8Var = new sn8(p42Var.getContext(), (byte) 18);
                        sn8Var.setOnClickListener(new yka(l8aVar, b));
                        int M = nm.M(8.0f);
                        int i4 = yle.xi;
                        int u0 = yle.u0(i4, uleVar);
                        int p = so2.p(yle.u0(i3, uleVar), 30);
                        qw9 h0 = yle.h0(M, M, M, M, u0, p, p);
                        wme M2 = ane.M(i4);
                        wme g = ane.g(i3, 30);
                        sn8Var.setBackground(h0);
                        ane.j(sn8Var, h0, M2, g, uleVar);
                        u0i.b(sn8Var, 0.05f, 1.5f);
                        sn8Var.addView(textView);
                        mme mmeVar = p42Var.a;
                        mmeVar.setClipChildren(false);
                        mmeVar.addView(sn8Var, euh.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    od6Var.setText(spannableStringBuilder);
                } else {
                    qzaVar.setVisibility(0);
                    if (wdaVar.J.f) {
                        qzaVar.setText(fj6.M0(2131747711, null));
                        p42Var.setSubtitle(fj6.M0(2131747709, null));
                    } else {
                        qzaVar.setText(fj6.M0(2131747668, null));
                        p42Var.setSubtitle(fj6.M0(2131747667, null));
                    }
                }
                p42Var.e(false, false);
                view = p42Var;
                break;
            case 6:
                lp4 lp4Var2 = new lp4(wdaVar.getContext(), y73Var);
                lp4Var2.setIsSingleCell(true);
                lp4Var2.setIgnoreHeightCheck(true);
                lp4Var2.setItemsCount(20);
                lp4Var2.setViewType(28);
                lp4Var2.x = false;
                view = lp4Var2;
                break;
            case 11:
            case 12:
                od6 od6Var2 = new od6(wdaVar.getContext(), null);
                od6Var2.setTextSize(1, 13.0f);
                ane.X(od6Var2, yle.s6, y73Var);
                ane.G(od6Var2, yle.D6, y73Var);
                int M3 = nm.M(16.0f);
                int M4 = nm.M(21.0f);
                od6Var2.setPadding(M4, M3, M4, M3);
                od6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                od6Var2.setGravity(17);
                od6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    od6Var2.setText(nm.S2(fj6.M0(2131743862, null), -1, 0, new l8a(this, (byte) 7), null));
                } else {
                    od6Var2.setText(fj6.M0(2131745086, null));
                }
                od6Var2.setLayoutParams(new oh9(-1, -2));
                view = od6Var2;
                break;
        }
        return new mg9(view);
    }
}
