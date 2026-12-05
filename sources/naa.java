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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class naa extends sd9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ raa d;

    public naa(raa raaVar) {
        this.d = raaVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        raa raaVar = this.d;
        qaa qaaVar = raaVar.F;
        int i = 0;
        if (raaVar.R) {
            arrayList.add(new kaa(0));
            arrayList.add(new kaa(6));
        } else {
            arrayList.add(new kaa(0));
            if (qaaVar != null) {
                faa faaVar = qaaVar.s;
                boolean z = qaaVar.j;
                if (qaaVar.b() <= 0 && (z || (!qaaVar.e && !qaaVar.m))) {
                    if (!TextUtils.isEmpty(faaVar.c)) {
                        arrayList.add(new kaa(7));
                    } else if (z) {
                        arrayList.add(new kaa(5));
                    } else if (qaaVar.a <= 0) {
                        arrayList.add(new kaa(5));
                    } else if (faaVar.b) {
                        arrayList.add(new kaa(8));
                    } else {
                        arrayList.add(new kaa(10));
                    }
                }
            }
            if (qaaVar != null) {
                ArrayList arrayList2 = qaaVar.g;
                ArrayList arrayList3 = qaaVar.i;
                if (qaaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new kaa((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new kaa((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (qaaVar != null) {
                if (qaaVar.e || qaaVar.m) {
                    if (qaaVar.b() <= 0) {
                        arrayList.add(new kaa(6));
                    } else {
                        arrayList.add(new kaa(4));
                    }
                } else if (qaaVar.k) {
                    arrayList.add(new kaa(11));
                } else {
                    faa faaVar2 = qaaVar.s;
                    if (qaaVar.b() < qaaVar.a && TextUtils.isEmpty(faaVar2.c) && !faaVar2.b) {
                        arrayList.add(new kaa(12));
                    }
                }
            }
        }
        arrayList.add(new kaa(9));
        f();
    }

    @Override // yd9
    public final int b() {
        return this.c.size();
    }

    @Override // yd9
    public final int d(int i) {
        return ((kaa) this.c.get(i)).a;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        TLRPC.Peer peer;
        TLRPC.Message message;
        long j;
        TLRPC.Chat chat;
        TLRPC.User user;
        String str;
        long j2;
        boolean z;
        float f;
        byte b;
        String str2;
        TLRPC.Message message2;
        if (ue9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            kaa kaaVar = (kaa) arrayList.get(i);
            w99 w99Var = (w99) ue9Var.a;
            TL_stories.StoryView storyView = kaaVar.b;
            TL_stories.StoryReaction storyReaction = kaaVar.c;
            if (storyView != null) {
                if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                    peer = storyView.peer_id;
                } else if (!(storyView instanceof TL_stories.TL_storyViewPublicForward) || (message2 = storyView.message) == null) {
                    peer = new TLRPC.TL_peerUser();
                    peer.user_id = storyView.user_id;
                } else {
                    peer = message2.peer_id;
                }
            } else if (storyReaction != null) {
                peer = storyReaction.peer_id;
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicForward) && (message = storyReaction.message) != null) {
                    peer = message.peer_id;
                }
            } else {
                peer = null;
            }
            long n = uh3.n(peer);
            raa raaVar = this.d;
            int i2 = raaVar.w;
            if (n >= 0) {
                user = kh7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = raaVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = nb9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        w99Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        w99Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        yaa yaaVar = raaVar.E;
                        w99Var.c(user2, chat, null, false, j3, yaaVar == null ? null : yaaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((kaa) arrayList.get(i + 1)).a : (byte) -1;
                    w99Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    w99Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = nb9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                w99Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    yaa yaaVar2 = raaVar.E;
                    w99Var.c(user3, null, null, z, j4, yaaVar2 == null ? null : yaaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    w99Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((kaa) arrayList.get(i + 1)).a : (byte) -1;
            w99Var.a = b3 == 1 || b3 == b || b3 == 12;
            w99Var.a(false, raaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        raa raaVar = this.d;
        int i2 = raaVar.w;
        w73 w73Var = raaVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new laa(this, raaVar.getContext(), b2);
                break;
            case 1:
                ka7 ka7Var = w99.I;
                view = new maa(i2, w73Var, this, raaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new laa(this, raaVar.getContext(), b);
                break;
            case 3:
                view = new cn4(raaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                vn4 vn4Var = new vn4(raaVar.getContext(), w73Var);
                vn4Var.setIsSingleCell(true);
                vn4Var.setViewType(28);
                vn4Var.x = false;
                view = vn4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                p42 p42Var = new p42(raaVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, w73Var, this, raaVar.getContext());
                ywa ywaVar = p42Var.d;
                if (i == 7) {
                    ywaVar.setVisibility(8);
                    p42Var.setSubtitle(ag6.M0(2131747845, null));
                } else if (i == 8) {
                    ywaVar.setVisibility(8);
                    p42Var.setSubtitle(ag6.M0(2131747900, null));
                } else if (i == 10) {
                    ywaVar.setVisibility(0);
                    ywaVar.setText(ag6.M0(2131745234, null));
                    p42Var.setSubtitle(ag6.M0(2131745236, null));
                } else if (raaVar.G.j) {
                    ywaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pl.U2(ag6.M0(2131750828, null)));
                    boolean N3 = kh7.s1(i2).N3();
                    ya6 ya6Var = p42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) pl.P2(ag6.M0(2131750827, null), -1, 0, new ax9(raaVar, (byte) 20), null));
                        String M0 = ag6.M0(2131748753, null);
                        ax9 ax9Var = new ax9(raaVar, (byte) 20);
                        ((LinearLayout.LayoutParams) ya6Var.getLayoutParams()).topMargin = pl.M(12.0f);
                        TextView textView = new TextView(p42Var.getContext());
                        textView.setText(M0);
                        int i3 = lvb.Ji;
                        hvb hvbVar = p42Var.n;
                        jwb.X(textView, i3, hvbVar);
                        textView.setPadding(pl.M(45.0f), pl.M(12.0f), pl.M(45.0f), pl.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(pl.o());
                        textView.setTextSize(1, 15.0f);
                        yx8 yx8Var = new yx8(p42Var.getContext(), (byte) 13);
                        yx8Var.setOnClickListener(new dya(ax9Var, (byte) 9));
                        int M = pl.M(8.0f);
                        int i4 = lvb.Fi;
                        int v0 = lvb.v0(i4, hvbVar);
                        int o = mo2.o(lvb.v0(i3, hvbVar), 30);
                        fg0 i0 = lvb.i0(M, M, M, M, v0, o, o);
                        fwb M2 = jwb.M(i4);
                        fwb g = jwb.g(i3, 30);
                        yx8Var.setBackground(i0);
                        jwb.j(yx8Var, i0, M2, g, hvbVar);
                        x6f.b(yx8Var, 0.05f, 1.5f);
                        yx8Var.addView(textView);
                        zvb zvbVar = p42Var.a;
                        zvbVar.setClipChildren(false);
                        zvbVar.addView(yx8Var, j0f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    ya6Var.setText(spannableStringBuilder);
                } else {
                    ywaVar.setVisibility(0);
                    if (raaVar.G.f) {
                        ywaVar.setText(ag6.M0(2131747853, null));
                        p42Var.setSubtitle(ag6.M0(2131747851, null));
                    } else {
                        ywaVar.setText(ag6.M0(2131747810, null));
                        p42Var.setSubtitle(ag6.M0(2131747809, null));
                    }
                }
                p42Var.e(false, false);
                view = p42Var;
                break;
            case 6:
                vn4 vn4Var2 = new vn4(raaVar.getContext(), w73Var);
                vn4Var2.setIsSingleCell(true);
                vn4Var2.setIgnoreHeightCheck(true);
                vn4Var2.setItemsCount(20);
                vn4Var2.setViewType(28);
                vn4Var2.x = false;
                view = vn4Var2;
                break;
            case 11:
            case 12:
                ya6 ya6Var2 = new ya6(raaVar.getContext(), null);
                ya6Var2.setTextSize(1, 13.0f);
                jwb.X(ya6Var2, lvb.y6, w73Var);
                jwb.G(ya6Var2, lvb.J6, w73Var);
                int M3 = pl.M(16.0f);
                int M4 = pl.M(21.0f);
                ya6Var2.setPadding(M4, M3, M4, M3);
                ya6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                ya6Var2.setGravity(17);
                ya6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    ya6Var2.setText(pl.P2(ag6.M0(2131744041, null), -1, 0, new ax9(this, (byte) 19), null));
                } else {
                    ya6Var2.setText(ag6.M0(2131745235, null));
                }
                ya6Var2.setLayoutParams(new ge9(-1, -2));
                view = ya6Var2;
                break;
        }
        return new dd9(view);
    }
}
