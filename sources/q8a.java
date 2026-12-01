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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class q8a extends sb9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ u8a d;

    public q8a(u8a u8aVar) {
        this.d = u8aVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        u8a u8aVar = this.d;
        t8a t8aVar = u8aVar.F;
        int i = 0;
        if (u8aVar.R) {
            arrayList.add(new n8a(0));
            arrayList.add(new n8a(6));
        } else {
            arrayList.add(new n8a(0));
            if (t8aVar != null) {
                i8a i8aVar = t8aVar.s;
                boolean z = t8aVar.j;
                if (t8aVar.b() <= 0 && (z || (!t8aVar.e && !t8aVar.m))) {
                    if (!TextUtils.isEmpty(i8aVar.c)) {
                        arrayList.add(new n8a(7));
                    } else if (z) {
                        arrayList.add(new n8a(5));
                    } else if (t8aVar.a <= 0) {
                        arrayList.add(new n8a(5));
                    } else if (i8aVar.b) {
                        arrayList.add(new n8a(8));
                    } else {
                        arrayList.add(new n8a(10));
                    }
                }
            }
            if (t8aVar != null) {
                ArrayList arrayList2 = t8aVar.g;
                ArrayList arrayList3 = t8aVar.i;
                if (t8aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new n8a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new n8a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (t8aVar != null) {
                if (t8aVar.e || t8aVar.m) {
                    if (t8aVar.b() <= 0) {
                        arrayList.add(new n8a(6));
                    } else {
                        arrayList.add(new n8a(4));
                    }
                } else if (t8aVar.k) {
                    arrayList.add(new n8a(11));
                } else {
                    i8a i8aVar2 = t8aVar.s;
                    if (t8aVar.b() < t8aVar.a && TextUtils.isEmpty(i8aVar2.c) && !i8aVar2.b) {
                        arrayList.add(new n8a(12));
                    }
                }
            }
        }
        arrayList.add(new n8a(9));
        f();
    }

    @Override // bc9
    public final int b() {
        return this.c.size();
    }

    @Override // bc9
    public final int d(int i) {
        return ((n8a) this.c.get(i)).a;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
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
        if (yc9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            n8a n8aVar = (n8a) arrayList.get(i);
            u79 u79Var = (u79) yc9Var.a;
            TL_stories.StoryView storyView = n8aVar.b;
            TL_stories.StoryReaction storyReaction = n8aVar.c;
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
            long n = bh3.n(peer);
            u8a u8aVar = this.d;
            int i2 = u8aVar.w;
            if (n >= 0) {
                user = fg7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = u8aVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = m99.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        u79Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        u79Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        a9a a9aVar = u8aVar.E;
                        u79Var.c(user2, chat, null, false, j3, a9aVar == null ? null : a9aVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((n8a) arrayList.get(i + 1)).a : (byte) -1;
                    u79Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    u79Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = m99.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                u79Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    a9a a9aVar2 = u8aVar.E;
                    u79Var.c(user3, null, null, z, j4, a9aVar2 == null ? null : a9aVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    u79Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((n8a) arrayList.get(i + 1)).a : (byte) -1;
            u79Var.a = b3 == 1 || b3 == b || b3 == 12;
            u79Var.a(false, u8aVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        u8a u8aVar = this.d;
        int i2 = u8aVar.w;
        d73 d73Var = u8aVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new o8a(this, u8aVar.getContext(), b2);
                break;
            case 1:
                g97 g97Var = u79.I;
                view = new p8a(i2, d73Var, this, u8aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new o8a(this, u8aVar.getContext(), b);
                break;
            case 3:
                view = new zl4(u8aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                sm4 sm4Var = new sm4(u8aVar.getContext(), d73Var);
                sm4Var.setIsSingleCell(true);
                sm4Var.setViewType(28);
                sm4Var.x = false;
                view = sm4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                byte b3 = 8;
                c42 c42Var = new c42(u8aVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, d73Var, this, u8aVar.getContext());
                rua ruaVar = c42Var.d;
                if (i == 7) {
                    ruaVar.setVisibility(8);
                    c42Var.setSubtitle(ve6.M0(2131747890, null));
                } else if (i == 8) {
                    ruaVar.setVisibility(8);
                    c42Var.setSubtitle(ve6.M0(2131747945, null));
                } else if (i == 10) {
                    ruaVar.setVisibility(0);
                    ruaVar.setText(ve6.M0(2131745282, null));
                    c42Var.setSubtitle(ve6.M0(2131745284, null));
                } else if (u8aVar.G.j) {
                    ruaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gl.T2(ve6.M0(2131750828, null)));
                    boolean M3 = fg7.s1(i2).M3();
                    t96 t96Var = c42Var.e;
                    if (!M3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) gl.O2(ve6.M0(2131750827, null), -1, 0, new w0a(u8aVar, (byte) 14), null));
                        String M0 = ve6.M0(2131748756, null);
                        w0a w0aVar = new w0a(u8aVar, (byte) 14);
                        ((LinearLayout.LayoutParams) t96Var.getLayoutParams()).topMargin = gl.M(12.0f);
                        TextView textView = new TextView(c42Var.getContext());
                        textView.setText(M0);
                        int i3 = ctb.Ji;
                        ysb ysbVar = c42Var.n;
                        aub.X(textView, i3, ysbVar);
                        textView.setPadding(gl.M(45.0f), gl.M(12.0f), gl.M(45.0f), gl.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(gl.o());
                        textView.setTextSize(1, 15.0f);
                        aw8 aw8Var = new aw8(c42Var.getContext(), (byte) 13);
                        aw8Var.setOnClickListener(new mxa(w0aVar, b3));
                        int M = gl.M(8.0f);
                        int i4 = ctb.Fi;
                        int v0 = ctb.v0(i4, ysbVar);
                        int o = yn2.o(ctb.v0(i3, ysbVar), 30);
                        rf0 i0 = ctb.i0(M, M, M, M, v0, o, o);
                        wtb M2 = aub.M(i4);
                        wtb g = aub.g(i3, 30);
                        aw8Var.setBackground(i0);
                        aub.j(aw8Var, i0, M2, g, ysbVar);
                        f4f.b(aw8Var, 0.05f, 1.5f);
                        aw8Var.addView(textView);
                        qtb qtbVar = c42Var.a;
                        qtbVar.setClipChildren(false);
                        qtbVar.addView(aw8Var, uxe.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    t96Var.setText(spannableStringBuilder);
                } else {
                    ruaVar.setVisibility(0);
                    if (u8aVar.G.f) {
                        ruaVar.setText(ve6.M0(2131747898, null));
                        c42Var.setSubtitle(ve6.M0(2131747896, null));
                    } else {
                        ruaVar.setText(ve6.M0(2131747855, null));
                        c42Var.setSubtitle(ve6.M0(2131747854, null));
                    }
                }
                c42Var.e(false, false);
                view = c42Var;
                break;
            case 6:
                sm4 sm4Var2 = new sm4(u8aVar.getContext(), d73Var);
                sm4Var2.setIsSingleCell(true);
                sm4Var2.setIgnoreHeightCheck(true);
                sm4Var2.setItemsCount(20);
                sm4Var2.setViewType(28);
                sm4Var2.x = false;
                view = sm4Var2;
                break;
            case 11:
            case 12:
                t96 t96Var2 = new t96(u8aVar.getContext(), null);
                t96Var2.setTextSize(1, 13.0f);
                aub.X(t96Var2, ctb.y6, d73Var);
                aub.G(t96Var2, ctb.J6, d73Var);
                int M4 = gl.M(16.0f);
                int M5 = gl.M(21.0f);
                t96Var2.setPadding(M5, M4, M5, M4);
                t96Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                t96Var2.setGravity(17);
                t96Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    t96Var2.setText(gl.O2(ve6.M0(2131744092, null), -1, 0, new w0a(this, (byte) 13), null));
                } else {
                    t96Var2.setText(ve6.M0(2131745283, null));
                }
                t96Var2.setLayoutParams(new kc9(-1, -2));
                view = t96Var2;
                break;
        }
        return new db9(view);
    }
}
