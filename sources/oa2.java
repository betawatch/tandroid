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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oa2 extends e implements nu7 {
    public final Paint E;
    public whc F;
    public final ArrayList G;
    public final ArrayList H;
    public final LinkedHashMap I;
    public final ArrayList J;
    public final LinkedHashMap K;
    public final ArrayList L;
    public boolean M;
    public int N;
    public final int O;
    public boolean P;
    public boolean Q;
    public on0 R;
    public final TLRPC.ChatFull S;
    public final long T;
    public int U;
    public int V;
    public TLRPC.Chat W;
    public TL_stories.TL_premium_boostsStatus X;
    public int Y;
    public int Z;
    public boolean a;
    public boolean a0;
    public ma2 b;
    public final ga2 b0;
    public jd c;
    public re0 d;
    public ftb e;
    public rtb f;
    public la2 h;
    public gva n;
    public ftb r;
    public ric s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public oa2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().n4.c2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new ga2(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void c0(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (e0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03f9 A[EDGE_INSN: B:54:0x03f9->B:55:0x03f9 BREAK  A[LOOP:1: B:42:0x0355->B:53:0x0355], SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        LinkedHashMap linkedHashMap;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        SpannableStringBuilder spannableStringBuilder2;
        ArrayList arrayList;
        int i3;
        ArrayList<TLRPC.Reaction> arrayList2;
        LinkedHashMap linkedHashMap2;
        SpannableStringBuilder spannableStringBuilder3;
        setHasOwnBackground(true);
        TLRPC.Document document = null;
        this.simpleActionBar.setTitle(jh6.M0(2131746045, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 24));
        final byte b = 0;
        whc whcVar = new whc(this, new ia2(this, b), null, null);
        this.F = whcVar;
        whcVar.setSections(true);
        this.F.setSectionsDrawBackground(true);
        f6a f6aVar = new f6a(this, context);
        f6aVar.setFocusableInTouchMode(true);
        f6aVar.requestFocus();
        ftb ftbVar = new ftb(context);
        this.e = ftbVar;
        ftbVar.setHeight(56);
        ftb ftbVar2 = this.e;
        hxb.h(ftbVar2.e.h ? jwb.f6 : jwb.e6, null, ftbVar2);
        this.e.setTypeface(am.o());
        this.e.d(jwb.g6, jwb.O6, jwb.P6, jwb.Q6, jwb.R6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: ja2
            public final /* synthetic */ oa2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ftb ftbVar3;
                byte b2 = b;
                boolean z2 = false;
                byte b3 = 2;
                oa2 oa2Var = this.b;
                switch (b2) {
                    case 0:
                        if (oa2Var.e.e.h && (ftbVar3 = oa2Var.r) != null && ftbVar3.e.h) {
                            oa2Var.l0();
                        }
                        if (!oa2Var.e.e.h) {
                            z2 = oa2Var.a;
                            b3 = 1;
                        }
                        oa2Var.j0(b3, z2, true);
                        break;
                    case 1:
                        oa2Var.l0();
                        break;
                    default:
                        if (!oa2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = oa2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = oa2Var.Y;
                                if (i4 < i5) {
                                    vc9.f(-oa2Var.T, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            ftb ftbVar4 = oa2Var.r;
                            Boolean valueOf = (ftbVar4 == null || !oa2Var.S.paid_media_allowed) ? null : Boolean.valueOf(ftbVar4.e.h);
                            oa2Var.s.setLoading(true);
                            oa2Var.N = oa2Var.Z;
                            li7 messagesController = oa2Var.getMessagesController();
                            long j = oa2Var.T;
                            int i6 = oa2Var.Z;
                            ArrayList i0 = oa2Var.i0(false);
                            int i7 = oa2Var.V;
                            oa2Var.U = i7;
                            messagesController.U4(j, i6, i0, i7, valueOf, new ha2(oa2Var, b3), new ga2(oa2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        rtb rtbVar = new rtb(12, this.resourceProvider, context);
        this.f = rtbVar;
        hc6 textView = rtbVar.getTextView();
        int i4 = jwb.B6;
        hxb.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(jh6.M0(2131746067, null));
        yk5 yk5Var = new yk5(context);
        yk5Var.setText(jh6.M0(2131753745, null));
        hxb.h(jwb.d6, null, yk5Var);
        yk5Var.setTextSize(15.0f);
        yk5Var.setTopMargin(14);
        c0(yk5Var, false);
        ewb resourceProvider = getResourceProvider();
        int i5 = this.O;
        la2 la2Var = new la2(this, context, resourceProvider, i5);
        this.h = la2Var;
        byte b2 = 3;
        la2Var.setOnFocused(new ga2(this, b2));
        c0(this.h, false);
        rtb rtbVar2 = new rtb(12, this.resourceProvider, context);
        hxb.X(rtbVar2.getTextView(), i4, null);
        rtbVar2.setText(am.Q2(jh6.M0(2131746064, null), jwb.Xc, 0, new ga2(this, (byte) 4), getResourceProvider()));
        c0(rtbVar2, true);
        yk5 yk5Var2 = new yk5(context, this.resourceProvider);
        yk5Var2.setText(jh6.M0(2131748394, null));
        c0(yk5Var2, false);
        this.n = new gva(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.S;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().n4.t3.f();
            this.V = i;
            this.U = i;
        } else {
            i = chatFull.reactions_limit;
            this.V = i;
            this.U = i;
        }
        gva gvaVar = this.n;
        int f = getMessagesController().n4.t3.f();
        fva fvaVar = new fva();
        fvaVar.a = 1;
        fvaVar.b = f;
        fvaVar.e = new sma((byte) 9);
        gvaVar.d(i, fvaVar, new ha2(this, b2));
        c0(this.n, false);
        rtb rtbVar3 = new rtb(12, this.resourceProvider, context);
        rtbVar3.setTopPadding(12);
        rtbVar3.setBottomPadding(16);
        rtbVar3.setText(jh6.M0(2131748393, null));
        c0(rtbVar3, true);
        if (chatFull.paid_media_allowed) {
            ftb ftbVar3 = new ftb(context);
            this.r = ftbVar3;
            ftbVar3.f(jh6.M0(2131752377, null), false, false);
            c0(this.r, false);
            final byte b3 = 1;
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ja2
                public final /* synthetic */ oa2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ftb ftbVar32;
                    byte b22 = b3;
                    boolean z2 = false;
                    byte b32 = 2;
                    oa2 oa2Var = this.b;
                    switch (b22) {
                        case 0:
                            if (oa2Var.e.e.h && (ftbVar32 = oa2Var.r) != null && ftbVar32.e.h) {
                                oa2Var.l0();
                            }
                            if (!oa2Var.e.e.h) {
                                z2 = oa2Var.a;
                                b32 = 1;
                            }
                            oa2Var.j0(b32, z2, true);
                            break;
                        case 1:
                            oa2Var.l0();
                            break;
                        default:
                            if (!oa2Var.s.R) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = oa2Var.X;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = oa2Var.Y;
                                    if (i42 < i52) {
                                        vc9.f(-oa2Var.T, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                ftb ftbVar4 = oa2Var.r;
                                Boolean valueOf = (ftbVar4 == null || !oa2Var.S.paid_media_allowed) ? null : Boolean.valueOf(ftbVar4.e.h);
                                oa2Var.s.setLoading(true);
                                oa2Var.N = oa2Var.Z;
                                li7 messagesController = oa2Var.getMessagesController();
                                long j = oa2Var.T;
                                int i6 = oa2Var.Z;
                                ArrayList i0 = oa2Var.i0(false);
                                int i7 = oa2Var.V;
                                oa2Var.U = i7;
                                messagesController.U4(j, i6, i0, i7, valueOf, new ha2(oa2Var, b32), new ga2(oa2Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            rtb rtbVar4 = new rtb(12, this.resourceProvider, context);
            hxb.X(rtbVar4.getTextView(), i4, null);
            rtbVar4.setTopPadding(12);
            rtbVar4.setBottomPadding(70);
            rtbVar4.setText(am.a4(jh6.M0(2131752376, null), new ga2(this, (byte) 5)));
            c0(rtbVar4, true);
        } else {
            rtbVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        hxb.s(this.x, jwb.a7, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, b1f.e(-1, -1, ru7.D1));
        ric ricVar = new ric(getResourceProvider(), context, true);
        this.s = ricVar;
        ricVar.f();
        ric ricVar2 = this.s;
        ricVar2.getClass();
        ricVar2.i(new SpannableStringBuilder(jh6.M0(2131746046, null)), false, true);
        ricVar2.m0 = new SpannableStringBuilder("l");
        wo2 wo2Var = new wo2(R.drawable.mini_switch_lock, 0);
        wo2Var.n = 1;
        ricVar2.m0.setSpan(wo2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: ja2
            public final /* synthetic */ oa2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ftb ftbVar32;
                byte b22 = b4;
                boolean z2 = false;
                byte b32 = 2;
                oa2 oa2Var = this.b;
                switch (b22) {
                    case 0:
                        if (oa2Var.e.e.h && (ftbVar32 = oa2Var.r) != null && ftbVar32.e.h) {
                            oa2Var.l0();
                        }
                        if (!oa2Var.e.e.h) {
                            z2 = oa2Var.a;
                            b32 = 1;
                        }
                        oa2Var.j0(b32, z2, true);
                        break;
                    case 1:
                        oa2Var.l0();
                        break;
                    default:
                        if (!oa2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = oa2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = oa2Var.Y;
                                if (i42 < i52) {
                                    vc9.f(-oa2Var.T, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            ftb ftbVar4 = oa2Var.r;
                            Boolean valueOf = (ftbVar4 == null || !oa2Var.S.paid_media_allowed) ? null : Boolean.valueOf(ftbVar4.e.h);
                            oa2Var.s.setLoading(true);
                            oa2Var.N = oa2Var.Z;
                            li7 messagesController = oa2Var.getMessagesController();
                            long j = oa2Var.T;
                            int i6 = oa2Var.Z;
                            ArrayList i0 = oa2Var.i0(false);
                            int i7 = oa2Var.V;
                            oa2Var.U = i7;
                            messagesController.U4(j, i6, i0, i7, valueOf, new ha2(oa2Var, b32), new ga2(oa2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        f6aVar.addView(this.F);
        f6aVar.addView(this.w, b1f.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, b1f.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        m0();
        jd jdVar = new jd(this, context);
        this.c = jdVar;
        jdVar.setVisibility(4);
        f6aVar.addView(this.c, b1f.e(-1, -2, 80));
        this.R = new on0(0, new a55(this), r63.f, 350L, false);
        n0();
        o0();
        TLRPC.ChatReactions chatReactions = chatFull.available_reactions;
        boolean z2 = chatReactions instanceof TLRPC.TL_chatReactionsAll;
        ArrayList arrayList3 = this.L;
        ArrayList arrayList4 = this.J;
        LinkedHashMap linkedHashMap3 = this.I;
        if (!z2) {
            ArrayList arrayList5 = arrayList4;
            LinkedHashMap linkedHashMap4 = linkedHashMap3;
            if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                ArrayList<TLRPC.Reaction> arrayList6 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                int size = arrayList6.size();
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    if (i7 >= size) {
                        linkedHashMap = linkedHashMap4;
                        spannableStringBuilder2 = spannableStringBuilder4;
                        break;
                    }
                    TLRPC.Reaction reaction = arrayList6.get(i7);
                    i7++;
                    TLRPC.Reaction reaction2 = reaction;
                    if (!(reaction2 instanceof TLRPC.TL_reactionEmoji)) {
                        linkedHashMap = linkedHashMap4;
                        arrayList = arrayList5;
                        spannableStringBuilder2 = spannableStringBuilder4;
                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = (TLRPC.TL_reactionCustomEmoji) reaction2;
                            ma2 ma2Var = this.b;
                            i3 = i7;
                            an e = vc9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                            linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                            arrayList.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                            SpannableString spannableString = new SpannableString("e");
                            arrayList2 = arrayList6;
                            spannableString.setSpan(e, 0, spannableString.length(), 33);
                            spannableStringBuilder2.append((CharSequence) spannableString);
                            if (ma2Var != null) {
                                ma2Var.x(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
                            }
                            i6++;
                            if (i6 < i5) {
                                break;
                            }
                            i7 = i3;
                            spannableStringBuilder4 = spannableStringBuilder2;
                            arrayList5 = arrayList;
                            linkedHashMap4 = linkedHashMap;
                            arrayList6 = arrayList2;
                            document = null;
                        }
                    } else {
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                        if (tL_availableReaction != null) {
                            vc9.a(tL_availableReaction, linkedHashMap4, arrayList5, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
                            linkedHashMap = linkedHashMap4;
                            arrayList = arrayList5;
                            spannableStringBuilder2 = spannableStringBuilder4;
                            i6++;
                        } else {
                            continue;
                        }
                    }
                    arrayList2 = arrayList6;
                    i3 = i7;
                    if (i6 < i5) {
                    }
                }
                this.h.append(spannableStringBuilder2);
                j0(1, this.a, false);
                z = true;
                i2 = 2;
            } else {
                linkedHashMap = linkedHashMap4;
                ArrayList arrayList7 = arrayList5;
                boolean z3 = chatReactions instanceof TLRPC.TL_chatReactionsNone;
                if (z3 && chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                    i2 = 2;
                    j0(2, this.a, false);
                } else if (z3) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size2) {
                            spannableStringBuilder = spannableStringBuilder5;
                            z = true;
                            break;
                        }
                        Object obj = arrayList3.get(i9);
                        i9++;
                        ArrayList arrayList8 = arrayList7;
                        vc9.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList8, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
                        spannableStringBuilder = spannableStringBuilder5;
                        z = true;
                        i8++;
                        if (i8 >= i5) {
                            break;
                        }
                        spannableStringBuilder5 = spannableStringBuilder;
                        arrayList7 = arrayList8;
                    }
                    this.h.append(spannableStringBuilder);
                    i2 = 2;
                    j0(2, this.a, false);
                } else {
                    i2 = 2;
                }
            }
            this.e.f(jh6.M0(2131751112, null), (this.Z == i2 || this.a) ? z : false, false);
            this.h.K();
            if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                l0();
            }
            this.K.putAll(linkedHashMap);
            this.M = this.a;
            this.N = this.Z;
            this.fragmentView = f6aVar;
            return f6aVar;
        }
        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
        int size3 = arrayList3.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= size3) {
                linkedHashMap2 = linkedHashMap3;
                spannableStringBuilder3 = spannableStringBuilder6;
                break;
            }
            Object obj2 = arrayList3.get(i11);
            i11++;
            ArrayList arrayList9 = arrayList4;
            linkedHashMap2 = linkedHashMap3;
            vc9.a((TLRPC.TL_availableReaction) obj2, linkedHashMap2, arrayList9, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
            spannableStringBuilder3 = spannableStringBuilder6;
            i10++;
            if (i10 >= i5) {
                break;
            }
            spannableStringBuilder6 = spannableStringBuilder3;
            linkedHashMap3 = linkedHashMap2;
            arrayList4 = arrayList9;
        }
        this.h.append(spannableStringBuilder3);
        j0(0, this.a, false);
        i2 = 2;
        linkedHashMap = linkedHashMap2;
        z = true;
        this.e.f(jh6.M0(2131751112, null), (this.Z == i2 || this.a) ? z : false, false);
        this.h.K();
        if (chatFull.paid_media_allowed) {
            l0();
        }
        this.K.putAll(linkedHashMap);
        this.M = this.a;
        this.N = this.Z;
        this.fragmentView = f6aVar;
        return f6aVar;
    }

    public final void d0(an anVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(anVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            an[] anVarArr = (an[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), an.class);
            for (an anVar2 : anVarArr) {
                anVar2.setAnimateChanges();
            }
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.A1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            iq5 iq5Var = this.parentLayout;
            if (iq5Var == null || iq5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    public final boolean e0(boolean z) {
        final byte b = 1;
        boolean z2 = !this.I.keySet().equals(this.K.keySet());
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X;
        final byte b2 = 0;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < this.Y) {
            z2 = false;
        }
        if (this.M != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = jh6.M0(2131743409, "UnsavedChanges");
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131746065, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(jh6.M0(2131754201, "ApplyTheme"), new ud(this) { // from class: fa2
                public final /* synthetic */ oa2 b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar2, int i) {
                    byte b3 = b2;
                    oa2 oa2Var = this.b;
                    switch (b3) {
                        case 0:
                            oa2Var.s.performClick();
                            break;
                        default:
                            oa2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(jh6.M0(2131751365, null), new ud(this) { // from class: fa2
                public final /* synthetic */ oa2 b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar2, int i) {
                    byte b3 = b;
                    oa2 oa2Var = this.b;
                    switch (b3) {
                        case 0:
                            oa2Var.s.performClick();
                            break;
                        default:
                            oa2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    public final void f0(boolean z) {
        if (this.X == null) {
            return;
        }
        if (this.Z == 0) {
            this.Z = 1;
        }
        int size = i0(true).size();
        this.Y = size;
        if (this.X.level >= size) {
            this.s.g(null, true);
            return;
        }
        if (z) {
            m41.b0(this).Q(R.raw.chats_infotip, 36, am.V2(jh6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
        }
        this.s.setLvlRequiredState(this.Y);
    }

    public final void g0() {
        if (this.P) {
            this.P = false;
            if (!Build.MODEL.toLowerCase().startsWith("zte") || Build.VERSION.SDK_INT > 28) {
                this.h.clearFocus();
            } else {
                this.F.setFocusableInTouchMode(true);
                this.F.requestFocus();
            }
            ru7.e().k(ru7.l1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.F;
    }

    public final boolean h0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        an[] anVarArr = (an[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, an.class);
        for (an anVar : anVarArr) {
            this.I.remove(Long.valueOf(anVar.documentId));
            this.J.remove(Long.valueOf(anVar.documentId));
            this.b.A(Long.valueOf(anVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        f0(false);
        return true;
    }

    public final ArrayList i0(boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.J;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            Long l = (Long) obj;
            if (l.longValue() != -1) {
                ArrayList arrayList4 = this.L;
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
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i, boolean z, boolean z2) {
        if (this.Z == i && this.a == z) {
            return;
        }
        this.a = z;
        byte b = 1;
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int x0 = jwb.x0(null, z3 ? jwb.f6 : jwb.e6, false);
        ftb ftbVar = this.e;
        if (!z2) {
            hxb.h(z3 ? jwb.f6 : jwb.e6, null, ftbVar);
        } else if (z3) {
            ftbVar.b(x0, true);
        } else {
            ftbVar.setBackgroundColorAnimatedReverse(x0);
        }
        this.Z = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.F.h3.O(false);
                return;
            } else {
                g0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63.f).setListener(new l91((Object) this, (byte) 22)).start();
                this.h.setFocusableInTouchMode(false);
                this.F.h3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.F.h3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(r63.f).start();
            this.F.post(new ga2(this, b));
            LinkedHashMap linkedHashMap = this.I;
            if (linkedHashMap.isEmpty()) {
                this.b.L.clear();
                this.h.setText("");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ArrayList arrayList = this.L;
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    vc9.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.O) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                d8a d8aVar = this.b.q0;
                if (d8aVar != null) {
                    d8aVar.f();
                }
                f0(false);
            }
        }
    }

    public final void k0(float f) {
        float a = i2f.a(f, 0.0f, 1.0f);
        jd jdVar = this.c;
        if (jdVar != null && this.w != null) {
            jdVar.setTranslationY((1.0f - a) * jdVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        m0();
        o0();
    }

    public final void l0() {
        ftb ftbVar = this.r;
        boolean z = ftbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            ftbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            an anVar = (an) linkedHashMap.remove(-1L);
            if (anVar != null) {
                anVar.setRemoved(new gz1(this, anVar, (byte) 22));
            }
            d0(anVar);
            this.b.x(-1L, true);
            f0(false);
            this.h.setMaxLength(i);
            j0(this.Z, this.a, true);
        } else {
            ftbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                na2 na2Var = new na2(this);
                na2Var.cacheType = pm.f();
                na2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, na2Var);
                spannableString.setSpan(na2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                f0(true);
                d0(na2Var);
            } catch (Exception e) {
                lf4.g(e, true);
            }
            j0(this.Z, true, true);
        }
        this.h.k(true);
    }

    public final void m0() {
        if (this.w == null || this.s == null) {
            return;
        }
        on0 on0Var = this.R;
        int round = Math.round((1.0f - (on0Var != null ? on0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = am.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = am.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void n0() {
        if (this.c != null) {
            this.E.setColor(jwb.w0(jwb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void o0() {
        if (this.F == null) {
            return;
        }
        on0 on0Var = this.R;
        int X1 = am.X1(on0Var != null ? on0Var.e : 0.0f, am.M(72.0f), am.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        whc whcVar = this.F;
        xv5 xv5Var = this.mSystemInsets;
        oh0.i(whcVar, xv5Var.b, xv5Var.d, a.getCurrentActionBarHeight(), X1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.P) {
            if (z) {
                g0();
                return false;
            }
        } else if (!e0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        li7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        byte b = 0;
        if (M0 == null) {
            TLRPC.Chat Q = zk7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().b4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new ha2(this, b));
            getNotificationCenter().b(this, ru7.a5);
            this.L.addAll(getMediaDataController().n);
            ru7.e().k(ru7.l1, 512);
            getNotificationCenter().b(this, ru7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        am.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().U4(this.T, this.Z, i0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, ru7.a5);
        getNotificationCenter().n(this, ru7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        m0();
        n0();
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        this.a0 = true;
        this.h.setFocusable(false);
        super.onPause();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.a0) {
            this.a0 = false;
            this.h.setFocusable(true);
            this.h.setFocusableInTouchMode(true);
            if (this.P) {
                this.h.L(false);
                am.g3(new ga2(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ftb ftbVar = this.e;
            if (ftbVar == null || !(ftbVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            ftb ftbVar2 = this.e;
            ftbVar2.setBackgroundColor(jwb.x0(null, ftbVar2.e.h ? jwb.f6 : jwb.e6, false));
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        byte b = 1;
        if (z && this.Z != 2) {
            this.fragmentView.setFocusableInTouchMode(true);
            this.fragmentView.requestFocus();
            this.h.setFocusableInTouchMode(true);
        }
        if (z) {
            this.Q = true;
            if (z2) {
                return;
            }
            if (this.b == null) {
                ma2 ma2Var = new ma2(this, this, getParentActivity(), getResourceProvider(), jwb.w0(jwb.G6, getResourceProvider()));
                this.b = ma2Var;
                ma2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                hxb.h(jwb.d6, null, this.b);
                this.c.addView(this.b, b1f.e(-1, -2, 80));
                re0 re0Var = new re0(getParentActivity(), getResourceProvider());
                this.d = re0Var;
                re0Var.setOnBackspace(new ha2(this, b));
                this.c.addView(this.d, b1f.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.x((Long) obj, false);
                }
            }
            am.g3(new uc((byte) 22), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
