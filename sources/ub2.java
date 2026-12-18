// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ub2 extends e implements r18 {
    public final Paint H;
    public qsc I;
    public final ArrayList J;
    public final ArrayList K;
    public final LinkedHashMap L;
    public final ArrayList M;
    public final LinkedHashMap N;
    public final ArrayList O;
    public boolean P;
    public int Q;
    public final int R;
    public boolean S;
    public boolean T;
    public fo0 U;
    public final TLRPC.ChatFull V;
    public final long W;
    public int X;
    public int Y;
    public TLRPC.Chat Z;
    public boolean a;
    public TL_stories.TL_premium_boostsStatus a0;
    public sb2 b;
    public int b0;
    public ld c;
    public int c0;
    public df0 d;
    public boolean d0;
    public f3c e;
    public final mb2 e0;
    public r3c f;
    public rb2 h;
    public q4b n;
    public f3c r;
    public ntc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public ub2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.H = new Paint();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new LinkedHashMap();
        this.M = new ArrayList();
        this.N = new LinkedHashMap();
        this.O = new ArrayList();
        this.R = getMessagesController().q4.c2.f();
        this.S = false;
        this.c0 = -1;
        this.e0 = new mb2(this, (byte) 6);
        this.W = j;
        this.V = chatFull;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (k0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03cd A[EDGE_INSN: B:54:0x03cd->B:55:0x03cd BREAK  A[LOOP:1: B:42:0x0338->B:53:0x0338], SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        SpannableStringBuilder spannableStringBuilder2;
        int i3;
        ArrayList<TLRPC.Reaction> arrayList;
        SpannableStringBuilder spannableStringBuilder3;
        final byte b = 1;
        setHasOwnBackground(true);
        TLRPC.Document document = null;
        this.simpleActionBar.setTitle(on6.M0(2131745993, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 24));
        final byte b2 = 0;
        qsc qscVar = new qsc(this, new ob2(this, b2), null, null);
        this.I = qscVar;
        qscVar.setSections(true);
        this.I.setSectionsDrawBackground(true);
        gfa gfaVar = new gfa(this, context);
        gfaVar.setFocusableInTouchMode(true);
        gfaVar.requestFocus();
        f3c f3cVar = new f3c(context);
        this.e = f3cVar;
        f3cVar.setHeight(56);
        f3c f3cVar2 = this.e;
        m7c.h(f3cVar2.e.h ? j6c.Z5 : j6c.Y5, null, f3cVar2);
        this.e.setTypeface(cm.o());
        this.e.d(j6c.a6, j6c.I6, j6c.J6, j6c.K6, j6c.L6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: pb2
            public final /* synthetic */ ub2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f3c f3cVar3;
                byte b3 = b2;
                boolean z2 = false;
                byte b4 = 2;
                ub2 ub2Var = this.b;
                switch (b3) {
                    case 0:
                        if (ub2Var.e.e.h && (f3cVar3 = ub2Var.r) != null && f3cVar3.e.h) {
                            ub2Var.r0();
                        }
                        if (!ub2Var.e.e.h) {
                            z2 = ub2Var.a;
                            b4 = 1;
                        }
                        ub2Var.p0(b4, z2, true);
                        break;
                    case 1:
                        ub2Var.r0();
                        break;
                    default:
                        if (!ub2Var.s.U) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ub2Var.a0;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = ub2Var.b0;
                                if (i4 < i5) {
                                    yk9.f(-ub2Var.W, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            f3c f3cVar4 = ub2Var.r;
                            Boolean valueOf = (f3cVar4 == null || !ub2Var.V.paid_media_allowed) ? null : Boolean.valueOf(f3cVar4.e.h);
                            ub2Var.s.setLoading(true);
                            ub2Var.Q = ub2Var.c0;
                            ep7 messagesController = ub2Var.getMessagesController();
                            long j = ub2Var.W;
                            int i6 = ub2Var.c0;
                            ArrayList o0 = ub2Var.o0(false);
                            int i7 = ub2Var.Y;
                            ub2Var.X = i7;
                            messagesController.U4(j, i6, o0, i7, valueOf, new nb2(ub2Var, b4), new mb2(ub2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        r3c r3cVar = new r3c(12, this.resourceProvider, context);
        this.f = r3cVar;
        mi6 textView = r3cVar.getTextView();
        int i4 = j6c.v6;
        m7c.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(on6.M0(2131746015, null));
        qq5 qq5Var = new qq5(context);
        qq5Var.setText(on6.M0(2131753745, null));
        m7c.h(j6c.X5, null, qq5Var);
        qq5Var.setTextSize(15.0f);
        qq5Var.setTopMargin(14);
        i0(qq5Var, false);
        f6c resourceProvider = getResourceProvider();
        int i5 = this.R;
        rb2 rb2Var = new rb2(this, context, resourceProvider, i5);
        this.h = rb2Var;
        byte b3 = 3;
        rb2Var.setOnFocused(new mb2(this, b3));
        i0(this.h, false);
        r3c r3cVar2 = new r3c(12, this.resourceProvider, context);
        m7c.X(r3cVar2.getTextView(), i4, null);
        r3cVar2.setText(cm.Q2(on6.M0(2131746012, null), j6c.Rc, 0, new mb2(this, (byte) 4), getResourceProvider()));
        i0(r3cVar2, true);
        qq5 qq5Var2 = new qq5(context, this.resourceProvider);
        qq5Var2.setText(on6.M0(2131748349, null));
        i0(qq5Var2, false);
        this.n = new q4b(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.V;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().q4.t3.f();
            this.Y = i;
            this.X = i;
        } else {
            i = chatFull.reactions_limit;
            this.Y = i;
            this.X = i;
        }
        q4b q4bVar = this.n;
        int f = getMessagesController().q4.t3.f();
        p4b p4bVar = new p4b();
        p4bVar.a = 1;
        p4bVar.b = f;
        p4bVar.e = new ffa((byte) 16);
        q4bVar.d(i, p4bVar, new nb2(this, b3));
        i0(this.n, false);
        r3c r3cVar3 = new r3c(12, this.resourceProvider, context);
        r3cVar3.setTopPadding(12);
        r3cVar3.setBottomPadding(16);
        r3cVar3.setText(on6.M0(2131748348, null));
        i0(r3cVar3, true);
        if (chatFull.paid_media_allowed) {
            f3c f3cVar3 = new f3c(context);
            this.r = f3cVar3;
            f3cVar3.f(on6.M0(2131752377, null), false, false);
            i0(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: pb2
                public final /* synthetic */ ub2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f3c f3cVar32;
                    byte b32 = b;
                    boolean z2 = false;
                    byte b4 = 2;
                    ub2 ub2Var = this.b;
                    switch (b32) {
                        case 0:
                            if (ub2Var.e.e.h && (f3cVar32 = ub2Var.r) != null && f3cVar32.e.h) {
                                ub2Var.r0();
                            }
                            if (!ub2Var.e.e.h) {
                                z2 = ub2Var.a;
                                b4 = 1;
                            }
                            ub2Var.p0(b4, z2, true);
                            break;
                        case 1:
                            ub2Var.r0();
                            break;
                        default:
                            if (!ub2Var.s.U) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ub2Var.a0;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = ub2Var.b0;
                                    if (i42 < i52) {
                                        yk9.f(-ub2Var.W, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                f3c f3cVar4 = ub2Var.r;
                                Boolean valueOf = (f3cVar4 == null || !ub2Var.V.paid_media_allowed) ? null : Boolean.valueOf(f3cVar4.e.h);
                                ub2Var.s.setLoading(true);
                                ub2Var.Q = ub2Var.c0;
                                ep7 messagesController = ub2Var.getMessagesController();
                                long j = ub2Var.W;
                                int i6 = ub2Var.c0;
                                ArrayList o0 = ub2Var.o0(false);
                                int i7 = ub2Var.Y;
                                ub2Var.X = i7;
                                messagesController.U4(j, i6, o0, i7, valueOf, new nb2(ub2Var, b4), new mb2(ub2Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            r3c r3cVar4 = new r3c(12, this.resourceProvider, context);
            m7c.X(r3cVar4.getTextView(), i4, null);
            r3cVar4.setTopPadding(12);
            r3cVar4.setBottomPadding(70);
            r3cVar4.setText(cm.a4(on6.M0(2131752376, null), new mb2(this, (byte) 5)));
            i0(r3cVar4, true);
        } else {
            r3cVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        m7c.s(this.x, j6c.U6, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, zdf.e(-1, -1, v18.D1));
        ntc ntcVar = new ntc(getResourceProvider(), context, true);
        this.s = ntcVar;
        ntcVar.f();
        ntc ntcVar2 = this.s;
        ntcVar2.getClass();
        ntcVar2.i(new SpannableStringBuilder(on6.M0(2131745994, null)), false, true);
        ntcVar2.p0 = new SpannableStringBuilder("l");
        mq2 mq2Var = new mq2(R.drawable.mini_switch_lock, 0);
        mq2Var.n = 1;
        ntcVar2.p0.setSpan(mq2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: pb2
            public final /* synthetic */ ub2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f3c f3cVar32;
                byte b32 = b4;
                boolean z2 = false;
                byte b42 = 2;
                ub2 ub2Var = this.b;
                switch (b32) {
                    case 0:
                        if (ub2Var.e.e.h && (f3cVar32 = ub2Var.r) != null && f3cVar32.e.h) {
                            ub2Var.r0();
                        }
                        if (!ub2Var.e.e.h) {
                            z2 = ub2Var.a;
                            b42 = 1;
                        }
                        ub2Var.p0(b42, z2, true);
                        break;
                    case 1:
                        ub2Var.r0();
                        break;
                    default:
                        if (!ub2Var.s.U) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ub2Var.a0;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = ub2Var.b0;
                                if (i42 < i52) {
                                    yk9.f(-ub2Var.W, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            f3c f3cVar4 = ub2Var.r;
                            Boolean valueOf = (f3cVar4 == null || !ub2Var.V.paid_media_allowed) ? null : Boolean.valueOf(f3cVar4.e.h);
                            ub2Var.s.setLoading(true);
                            ub2Var.Q = ub2Var.c0;
                            ep7 messagesController = ub2Var.getMessagesController();
                            long j = ub2Var.W;
                            int i6 = ub2Var.c0;
                            ArrayList o0 = ub2Var.o0(false);
                            int i7 = ub2Var.Y;
                            ub2Var.X = i7;
                            messagesController.U4(j, i6, o0, i7, valueOf, new nb2(ub2Var, b42), new mb2(ub2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        gfaVar.addView(this.I);
        gfaVar.addView(this.w, zdf.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, zdf.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        s0();
        ld ldVar = new ld(this, context);
        this.c = ldVar;
        ldVar.setVisibility(4);
        gfaVar.addView(this.c, zdf.e(-1, -2, 80));
        this.U = new fo0(0, new sud((Object) this, (byte) 20), i83.f, 350L, false);
        t0();
        u0();
        TLRPC.ChatReactions chatReactions = chatFull.available_reactions;
        boolean z2 = chatReactions instanceof TLRPC.TL_chatReactionsAll;
        ArrayList arrayList2 = this.O;
        ArrayList arrayList3 = this.M;
        LinkedHashMap linkedHashMap = this.L;
        if (z2) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
            int size = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    spannableStringBuilder3 = spannableStringBuilder4;
                    break;
                }
                Object obj = arrayList2.get(i7);
                i7++;
                yk9.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
                spannableStringBuilder3 = spannableStringBuilder4;
                i6++;
                if (i6 >= i5) {
                    break;
                }
                spannableStringBuilder4 = spannableStringBuilder3;
            }
            this.h.append(spannableStringBuilder3);
            p0(0, this.a, false);
            z = true;
        } else {
            if (!(chatReactions instanceof TLRPC.TL_chatReactionsSome)) {
                boolean z3 = chatReactions instanceof TLRPC.TL_chatReactionsNone;
                if (z3 && chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                    i2 = 2;
                    p0(2, this.a, false);
                } else {
                    if (z3) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                        int size2 = arrayList2.size();
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size2) {
                                spannableStringBuilder = spannableStringBuilder5;
                                z = true;
                                break;
                            }
                            Object obj2 = arrayList2.get(i9);
                            i9++;
                            yk9.a((TLRPC.TL_availableReaction) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
                            spannableStringBuilder = spannableStringBuilder5;
                            z = true;
                            i8++;
                            if (i8 >= i5) {
                                break;
                            }
                            spannableStringBuilder5 = spannableStringBuilder;
                        }
                        this.h.append(spannableStringBuilder);
                        i2 = 2;
                        p0(2, this.a, false);
                        this.e.f(on6.M0(2131751112, null), (this.c0 == i2 || this.a) ? z : false, false);
                        this.h.K();
                        if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                            r0();
                        }
                        this.N.putAll(linkedHashMap);
                        this.P = this.a;
                        this.Q = this.c0;
                        this.fragmentView = gfaVar;
                        return gfaVar;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(on6.M0(2131751112, null), (this.c0 == i2 || this.a) ? z : false, false);
                this.h.K();
                if (chatFull.paid_media_allowed) {
                    r0();
                }
                this.N.putAll(linkedHashMap);
                this.P = this.a;
                this.Q = this.c0;
                this.fragmentView = gfaVar;
                return gfaVar;
            }
            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
            ArrayList<TLRPC.Reaction> arrayList4 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
            int size3 = arrayList4.size();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= size3) {
                    spannableStringBuilder2 = spannableStringBuilder6;
                    break;
                }
                TLRPC.Reaction reaction = arrayList4.get(i11);
                i11++;
                TLRPC.Reaction reaction2 = reaction;
                if (!(reaction2 instanceof TLRPC.TL_reactionEmoji)) {
                    spannableStringBuilder2 = spannableStringBuilder6;
                    if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = (TLRPC.TL_reactionCustomEmoji) reaction2;
                        sb2 sb2Var = this.b;
                        i3 = i11;
                        cn e = yk9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                        arrayList3.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (sb2Var != null) {
                            sb2Var.w(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
                        }
                        i10++;
                        if (i10 < i5) {
                            break;
                        }
                        i11 = i3;
                        arrayList4 = arrayList;
                        document = null;
                        spannableStringBuilder6 = spannableStringBuilder2;
                    }
                } else {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                    if (tL_availableReaction != null) {
                        yk9.a(tL_availableReaction, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
                        spannableStringBuilder2 = spannableStringBuilder6;
                        i10++;
                    } else {
                        continue;
                    }
                }
                arrayList = arrayList4;
                i3 = i11;
                if (i10 < i5) {
                }
            }
            this.h.append(spannableStringBuilder2);
            p0(1, this.a, false);
            z = true;
        }
        i2 = 2;
        this.e.f(on6.M0(2131751112, null), (this.c0 == i2 || this.a) ? z : false, false);
        this.h.K();
        if (chatFull.paid_media_allowed) {
        }
        this.N.putAll(linkedHashMap);
        this.P = this.a;
        this.Q = this.c0;
        this.fragmentView = gfaVar;
        return gfaVar;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            aw5 aw5Var = this.parentLayout;
            if (aw5Var == null || aw5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.I;
    }

    public final void i0(View view, boolean z) {
        this.J.add(view);
        this.K.add(Boolean.valueOf(z));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(cn cnVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(cnVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            cn[] cnVarArr = (cn[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), cn.class);
            for (cn cnVar2 : cnVarArr) {
                cnVar2.setAnimateChanges();
            }
        }
    }

    public final boolean k0(boolean z) {
        final byte b = 1;
        boolean z2 = !this.L.keySet().equals(this.N.keySet());
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.a0;
        final byte b2 = 0;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = on6.M0(2131743357, "UnsavedChanges");
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131746013, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(on6.M0(2131754201, "ApplyTheme"), new wd(this) { // from class: lb2
                public final /* synthetic */ ub2 b;

                {
                    this.b = this;
                }

                @Override // wd
                public final void p(ee eeVar2, int i) {
                    byte b3 = b2;
                    ub2 ub2Var = this.b;
                    switch (b3) {
                        case 0:
                            ub2Var.s.performClick();
                            break;
                        default:
                            ub2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(on6.M0(2131751365, null), new wd(this) { // from class: lb2
                public final /* synthetic */ ub2 b;

                {
                    this.b = this;
                }

                @Override // wd
                public final void p(ee eeVar2, int i) {
                    byte b3 = b;
                    ub2 ub2Var = this.b;
                    switch (b3) {
                        case 0:
                            ub2Var.s.performClick();
                            break;
                        default:
                            ub2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    public final void l0(boolean z) {
        if (this.a0 == null) {
            return;
        }
        if (this.c0 == 0) {
            this.c0 = 1;
        }
        int size = o0(true).size();
        this.b0 = size;
        if (this.a0.level >= size) {
            this.s.g(null, true);
            return;
        }
        if (z) {
            d51.b0(this).Q(R.raw.chats_infotip, 36, cm.V2(on6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
        }
        this.s.setLvlRequiredState(this.b0);
    }

    public final void m0() {
        if (this.S) {
            this.S = false;
            if (!Build.MODEL.toLowerCase().startsWith("zte") || Build.VERSION.SDK_INT > 28) {
                this.h.clearFocus();
            } else {
                this.I.setFocusableInTouchMode(true);
                this.I.requestFocus();
            }
            v18.e().k(v18.l1, 512);
            this.c.setLayerType(2, null);
            this.U.a(false, true);
        }
    }

    public final boolean n0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        cn[] cnVarArr = (cn[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, cn.class);
        for (cn cnVar : cnVarArr) {
            this.L.remove(Long.valueOf(cnVar.documentId));
            this.M.remove(Long.valueOf(cnVar.documentId));
            this.b.z(Long.valueOf(cnVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        l0(false);
        return true;
    }

    public final ArrayList o0(boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.M;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            Long l = (Long) obj;
            if (l.longValue() != -1) {
                ArrayList arrayList4 = this.O;
                int size2 = arrayList4.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                        tL_reactionCustomEmoji.document_id = l.longValue();
                        arrayList.add(tL_reactionCustomEmoji);
                        arrayList2.add(tL_reactionCustomEmoji);
                        break;
                    }
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj2;
                    if (l.longValue() == tL_availableReaction.activate_animation.id) {
                        TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                        tL_reactionEmoji.emoticon = tL_availableReaction.reaction;
                        arrayList.add(tL_reactionEmoji);
                        break;
                    }
                }
            }
        }
        return z ? arrayList2 : arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.S) {
            if (z) {
                m0();
                return false;
            }
        } else if (!k0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ep7 messagesController = getMessagesController();
        long j = this.W;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.Z = M0;
        byte b = 0;
        if (M0 == null) {
            TLRPC.Chat Q = sr7.a0(this.currentAccount).Q(j);
            this.Z = Q;
            if (Q != null) {
                getMessagesController().b4(this.Z, true);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().G0().a(-j, new nb2(this, b));
            getNotificationCenter().b(this, v18.a5);
            this.O.addAll(getMediaDataController().n);
            v18.e().k(v18.l1, 512);
            getNotificationCenter().b(this, v18.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        cm.r(this.e0);
        if (this.c0 == 2 && (this.Y != this.X || (this.Q != 2 && !this.P && !this.a))) {
            getMessagesController().U4(this.W, this.c0, o0(false), this.Y, null, null, null);
        }
        getNotificationCenter().n(this, v18.a5);
        getNotificationCenter().n(this, v18.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        s0();
        t0();
        u0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        this.d0 = true;
        this.h.setFocusable(false);
        super.onPause();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.d0) {
            this.d0 = false;
            this.h.setFocusable(true);
            this.h.setFocusableInTouchMode(true);
            if (this.S) {
                this.h.L(false);
                cm.g3(new mb2(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f3c f3cVar = this.e;
            if (f3cVar == null || !(f3cVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            f3c f3cVar2 = this.e;
            f3cVar2.setBackgroundColor(j6c.v0(null, f3cVar2.e.h ? j6c.Z5 : j6c.Y5, false));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        byte b = 1;
        if (z && this.c0 != 2) {
            this.fragmentView.setFocusableInTouchMode(true);
            this.fragmentView.requestFocus();
            this.h.setFocusableInTouchMode(true);
        }
        if (z) {
            this.T = true;
            if (z2) {
                return;
            }
            if (this.b == null) {
                sb2 sb2Var = new sb2(this, this, getParentActivity(), getResourceProvider(), j6c.u0(j6c.A6, getResourceProvider()));
                this.b = sb2Var;
                sb2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                m7c.h(j6c.X5, null, this.b);
                this.c.addView(this.b, zdf.e(-1, -2, 80));
                df0 df0Var = new df0(getParentActivity(), getResourceProvider());
                this.d = df0Var;
                df0Var.setOnBackspace(new nb2(this, b));
                this.c.addView(this.d, zdf.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.M;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.w((Long) obj, false);
                }
            }
            cm.g3(new vc((byte) 22), 200L);
        }
    }

    public final void p0(int i, boolean z, boolean z2) {
        if (this.c0 == i && this.a == z) {
            return;
        }
        this.a = z;
        byte b = 1;
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int v0 = j6c.v0(null, z3 ? j6c.Z5 : j6c.Y5, false);
        f3c f3cVar = this.e;
        if (!z2) {
            m7c.h(z3 ? j6c.Z5 : j6c.Y5, null, f3cVar);
        } else if (z3) {
            f3cVar.b(v0, true);
        } else {
            f3cVar.setBackgroundColorAnimatedReverse(v0);
        }
        this.c0 = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.I.k3.O(false);
                return;
            } else {
                m0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83.f).setListener(new fa1((Object) this, (byte) 23)).start();
                this.h.setFocusableInTouchMode(false);
                this.I.k3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.I.k3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(i83.f).start();
            this.I.post(new mb2(this, b));
            LinkedHashMap linkedHashMap = this.L;
            if (linkedHashMap.isEmpty()) {
                this.b.O.clear();
                this.h.setText("");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ArrayList arrayList = this.O;
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    yk9.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.R) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                hha hhaVar = this.b.t0;
                if (hhaVar != null) {
                    hhaVar.f();
                }
                l0(false);
            }
        }
    }

    public final void q0(float f) {
        float a = dff.a(f, 0.0f, 1.0f);
        ld ldVar = this.c;
        if (ldVar != null && this.w != null) {
            ldVar.setTranslationY((1.0f - a) * ldVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        s0();
        u0();
    }

    public final void r0() {
        f3c f3cVar = this.r;
        boolean z = f3cVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            f3cVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            cn cnVar = (cn) linkedHashMap.remove(-1L);
            if (cnVar != null) {
                cnVar.setRemoved(new e02(this, cnVar, (byte) 21));
            }
            j0(cnVar);
            this.b.w(-1L, true);
            l0(false);
            this.h.setMaxLength(i);
            p0(this.c0, this.a, true);
        } else {
            f3cVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                tb2 tb2Var = new tb2(this);
                tb2Var.cacheType = rm.f();
                tb2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, tb2Var);
                spannableString.setSpan(tb2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                l0(true);
                j0(tb2Var);
            } catch (Exception e) {
                pj4.g(e, true);
            }
            p0(this.c0, true, true);
        }
        this.h.k(true);
    }

    public final void s0() {
        if (this.w == null || this.s == null) {
            return;
        }
        fo0 fo0Var = this.U;
        int round = Math.round((1.0f - (fo0Var != null ? fo0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = cm.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = cm.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void t0() {
        if (this.c != null) {
            this.H.setColor(j6c.u0(j6c.X5, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void u0() {
        if (this.I == null) {
            return;
        }
        fo0 fo0Var = this.U;
        int X1 = cm.X1(fo0Var != null ? fo0Var.e : 0.0f, cm.M(72.0f), cm.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        qsc qscVar = this.I;
        u16 u16Var = this.mSystemInsets;
        zh0.i(qscVar, u16Var.b, u16Var.d, a.getCurrentActionBarHeight(), X1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
