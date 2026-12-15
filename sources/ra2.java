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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ra2 extends e implements ov7 {
    public final Paint E;
    public yjc F;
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
    public pa2 b;
    public final ja2 b0;
    public kd c;
    public se0 d;
    public cvb e;
    public ovb f;
    public oa2 h;
    public swa n;
    public cvb r;
    public tkc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public ra2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().n4.b2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new ja2(this, (byte) 6);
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
        this.simpleActionBar.setTitle(ii6.M0(2131746029, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 24));
        final byte b = 0;
        yjc yjcVar = new yjc(this, new la2(this, b), null, null);
        this.F = yjcVar;
        yjcVar.setSections(true);
        this.F.setSectionsDrawBackground(true);
        n7a n7aVar = new n7a(this, context);
        n7aVar.setFocusableInTouchMode(true);
        n7aVar.requestFocus();
        cvb cvbVar = new cvb(context);
        this.e = cvbVar;
        cvbVar.setHeight(56);
        cvb cvbVar2 = this.e;
        gzb.h(cvbVar2.e.h ? eyb.Z5 : eyb.Y5, null, cvbVar2);
        this.e.setTypeface(bm.o());
        this.e.d(eyb.a6, eyb.I6, eyb.J6, eyb.K6, eyb.L6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: ma2
            public final /* synthetic */ ra2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cvb cvbVar3;
                byte b2 = b;
                boolean z2 = false;
                byte b3 = 2;
                ra2 ra2Var = this.b;
                switch (b2) {
                    case 0:
                        if (ra2Var.e.e.h && (cvbVar3 = ra2Var.r) != null && cvbVar3.e.h) {
                            ra2Var.l0();
                        }
                        if (!ra2Var.e.e.h) {
                            z2 = ra2Var.a;
                            b3 = 1;
                        }
                        ra2Var.j0(b3, z2, true);
                        break;
                    case 1:
                        ra2Var.l0();
                        break;
                    default:
                        if (!ra2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ra2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = ra2Var.Y;
                                if (i4 < i5) {
                                    be9.f(-ra2Var.T, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            cvb cvbVar4 = ra2Var.r;
                            Boolean valueOf = (cvbVar4 == null || !ra2Var.S.paid_media_allowed) ? null : Boolean.valueOf(cvbVar4.e.h);
                            ra2Var.s.setLoading(true);
                            ra2Var.N = ra2Var.Z;
                            mj7 messagesController = ra2Var.getMessagesController();
                            long j = ra2Var.T;
                            int i6 = ra2Var.Z;
                            ArrayList i0 = ra2Var.i0(false);
                            int i7 = ra2Var.V;
                            ra2Var.U = i7;
                            messagesController.U4(j, i6, i0, i7, valueOf, new ka2(ra2Var, b3), new ja2(ra2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        ovb ovbVar = new ovb(12, this.resourceProvider, context);
        this.f = ovbVar;
        gd6 textView = ovbVar.getTextView();
        int i4 = eyb.v6;
        gzb.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(ii6.M0(2131746051, null));
        wl5 wl5Var = new wl5(context);
        wl5Var.setText(ii6.M0(2131753745, null));
        gzb.h(eyb.X5, null, wl5Var);
        wl5Var.setTextSize(15.0f);
        wl5Var.setTopMargin(14);
        c0(wl5Var, false);
        ayb resourceProvider = getResourceProvider();
        int i5 = this.O;
        oa2 oa2Var = new oa2(this, context, resourceProvider, i5);
        this.h = oa2Var;
        byte b2 = 3;
        oa2Var.setOnFocused(new ja2(this, b2));
        c0(this.h, false);
        ovb ovbVar2 = new ovb(12, this.resourceProvider, context);
        gzb.X(ovbVar2.getTextView(), i4, null);
        ovbVar2.setText(bm.Q2(ii6.M0(2131746048, null), eyb.Rc, 0, new ja2(this, (byte) 4), getResourceProvider()));
        c0(ovbVar2, true);
        wl5 wl5Var2 = new wl5(context, this.resourceProvider);
        wl5Var2.setText(ii6.M0(2131748385, null));
        c0(wl5Var2, false);
        this.n = new swa(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.S;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().n4.s3.f();
            this.V = i;
            this.U = i;
        } else {
            i = chatFull.reactions_limit;
            this.V = i;
            this.U = i;
        }
        swa swaVar = this.n;
        int f = getMessagesController().n4.s3.f();
        rwa rwaVar = new rwa();
        rwaVar.a = 1;
        rwaVar.b = f;
        rwaVar.e = new kja((byte) 11);
        swaVar.d(i, rwaVar, new ka2(this, b2));
        c0(this.n, false);
        ovb ovbVar3 = new ovb(12, this.resourceProvider, context);
        ovbVar3.setTopPadding(12);
        ovbVar3.setBottomPadding(16);
        ovbVar3.setText(ii6.M0(2131748384, null));
        c0(ovbVar3, true);
        if (chatFull.paid_media_allowed) {
            cvb cvbVar3 = new cvb(context);
            this.r = cvbVar3;
            cvbVar3.f(ii6.M0(2131752377, null), false, false);
            c0(this.r, false);
            final byte b3 = 1;
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ma2
                public final /* synthetic */ ra2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    cvb cvbVar32;
                    byte b22 = b3;
                    boolean z2 = false;
                    byte b32 = 2;
                    ra2 ra2Var = this.b;
                    switch (b22) {
                        case 0:
                            if (ra2Var.e.e.h && (cvbVar32 = ra2Var.r) != null && cvbVar32.e.h) {
                                ra2Var.l0();
                            }
                            if (!ra2Var.e.e.h) {
                                z2 = ra2Var.a;
                                b32 = 1;
                            }
                            ra2Var.j0(b32, z2, true);
                            break;
                        case 1:
                            ra2Var.l0();
                            break;
                        default:
                            if (!ra2Var.s.R) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ra2Var.X;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = ra2Var.Y;
                                    if (i42 < i52) {
                                        be9.f(-ra2Var.T, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                cvb cvbVar4 = ra2Var.r;
                                Boolean valueOf = (cvbVar4 == null || !ra2Var.S.paid_media_allowed) ? null : Boolean.valueOf(cvbVar4.e.h);
                                ra2Var.s.setLoading(true);
                                ra2Var.N = ra2Var.Z;
                                mj7 messagesController = ra2Var.getMessagesController();
                                long j = ra2Var.T;
                                int i6 = ra2Var.Z;
                                ArrayList i0 = ra2Var.i0(false);
                                int i7 = ra2Var.V;
                                ra2Var.U = i7;
                                messagesController.U4(j, i6, i0, i7, valueOf, new ka2(ra2Var, b32), new ja2(ra2Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            ovb ovbVar4 = new ovb(12, this.resourceProvider, context);
            gzb.X(ovbVar4.getTextView(), i4, null);
            ovbVar4.setTopPadding(12);
            ovbVar4.setBottomPadding(70);
            ovbVar4.setText(bm.a4(ii6.M0(2131752376, null), new ja2(this, (byte) 5)));
            c0(ovbVar4, true);
        } else {
            ovbVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        gzb.s(this.x, eyb.U6, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, j3f.e(-1, -1, sv7.D1));
        tkc tkcVar = new tkc(getResourceProvider(), context, true);
        this.s = tkcVar;
        tkcVar.f();
        tkc tkcVar2 = this.s;
        tkcVar2.getClass();
        tkcVar2.i(new SpannableStringBuilder(ii6.M0(2131746030, null)), false, true);
        tkcVar2.m0 = new SpannableStringBuilder("l");
        ip2 ip2Var = new ip2(R.drawable.mini_switch_lock, 0);
        ip2Var.n = 1;
        tkcVar2.m0.setSpan(ip2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: ma2
            public final /* synthetic */ ra2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cvb cvbVar32;
                byte b22 = b4;
                boolean z2 = false;
                byte b32 = 2;
                ra2 ra2Var = this.b;
                switch (b22) {
                    case 0:
                        if (ra2Var.e.e.h && (cvbVar32 = ra2Var.r) != null && cvbVar32.e.h) {
                            ra2Var.l0();
                        }
                        if (!ra2Var.e.e.h) {
                            z2 = ra2Var.a;
                            b32 = 1;
                        }
                        ra2Var.j0(b32, z2, true);
                        break;
                    case 1:
                        ra2Var.l0();
                        break;
                    default:
                        if (!ra2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ra2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = ra2Var.Y;
                                if (i42 < i52) {
                                    be9.f(-ra2Var.T, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            cvb cvbVar4 = ra2Var.r;
                            Boolean valueOf = (cvbVar4 == null || !ra2Var.S.paid_media_allowed) ? null : Boolean.valueOf(cvbVar4.e.h);
                            ra2Var.s.setLoading(true);
                            ra2Var.N = ra2Var.Z;
                            mj7 messagesController = ra2Var.getMessagesController();
                            long j = ra2Var.T;
                            int i6 = ra2Var.Z;
                            ArrayList i0 = ra2Var.i0(false);
                            int i7 = ra2Var.V;
                            ra2Var.U = i7;
                            messagesController.U4(j, i6, i0, i7, valueOf, new ka2(ra2Var, b32), new ja2(ra2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        n7aVar.addView(this.F);
        n7aVar.addView(this.w, j3f.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, j3f.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        m0();
        kd kdVar = new kd(this, context);
        this.c = kdVar;
        kdVar.setVisibility(4);
        n7aVar.addView(this.c, j3f.e(-1, -2, 80));
        this.R = new on0(0, new yi9(this), f73.f, 350L, false);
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
                            pa2 pa2Var = this.b;
                            i3 = i7;
                            bn e = be9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                            linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                            arrayList.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                            SpannableString spannableString = new SpannableString("e");
                            arrayList2 = arrayList6;
                            spannableString.setSpan(e, 0, spannableString.length(), 33);
                            spannableStringBuilder2.append((CharSequence) spannableString);
                            if (pa2Var != null) {
                                pa2Var.x(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                            be9.a(tL_availableReaction, linkedHashMap4, arrayList5, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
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
                        be9.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList8, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
            this.e.f(ii6.M0(2131751112, null), (this.Z == i2 || this.a) ? z : false, false);
            this.h.K();
            if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                l0();
            }
            this.K.putAll(linkedHashMap);
            this.M = this.a;
            this.N = this.Z;
            this.fragmentView = n7aVar;
            return n7aVar;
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
            be9.a((TLRPC.TL_availableReaction) obj2, linkedHashMap2, arrayList9, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
        this.e.f(ii6.M0(2131751112, null), (this.Z == i2 || this.a) ? z : false, false);
        this.h.K();
        if (chatFull.paid_media_allowed) {
            l0();
        }
        this.K.putAll(linkedHashMap);
        this.M = this.a;
        this.N = this.Z;
        this.fragmentView = n7aVar;
        return n7aVar;
    }

    public final void d0(bn bnVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(bnVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            bn[] bnVarArr = (bn[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), bn.class);
            for (bn bnVar2 : bnVarArr) {
                bnVar2.setAnimateChanges();
            }
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.A1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            gr5 gr5Var = this.parentLayout;
            if (gr5Var == null || gr5Var.getLastFragment() != this) {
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
            String M0 = ii6.M0(2131743393, "UnsavedChanges");
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.M0(2131746049, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(ii6.M0(2131754201, "ApplyTheme"), new vd(this) { // from class: ia2
                public final /* synthetic */ ra2 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void o(de deVar2, int i) {
                    byte b3 = b2;
                    ra2 ra2Var = this.b;
                    switch (b3) {
                        case 0:
                            ra2Var.s.performClick();
                            break;
                        default:
                            ra2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(ii6.M0(2131751365, null), new vd(this) { // from class: ia2
                public final /* synthetic */ ra2 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void o(de deVar2, int i) {
                    byte b3 = b;
                    ra2 ra2Var = this.b;
                    switch (b3) {
                        case 0:
                            ra2Var.s.performClick();
                            break;
                        default:
                            ra2Var.finishFragment();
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
            m41.b0(this).Q(R.raw.chats_infotip, 36, bm.V2(ii6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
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
            sv7.e().k(sv7.l1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
        return this.F;
    }

    public final boolean h0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, bn.class);
        for (bn bnVar : bnVarArr) {
            this.I.remove(Long.valueOf(bnVar.documentId));
            this.J.remove(Long.valueOf(bnVar.documentId));
            this.b.A(Long.valueOf(bnVar.documentId));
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
        int v0 = eyb.v0(null, z3 ? eyb.Z5 : eyb.Y5, false);
        cvb cvbVar = this.e;
        if (!z2) {
            gzb.h(z3 ? eyb.Z5 : eyb.Y5, null, cvbVar);
        } else if (z3) {
            cvbVar.b(v0, true);
        } else {
            cvbVar.setBackgroundColorAnimatedReverse(v0);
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
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73.f).setListener(new o91((Object) this, (byte) 22)).start();
                this.h.setFocusableInTouchMode(false);
                this.F.h3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.F.h3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73.f).start();
            this.F.post(new ja2(this, b));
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
                    be9.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.O) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                l9a l9aVar = this.b.q0;
                if (l9aVar != null) {
                    l9aVar.f();
                }
                f0(false);
            }
        }
    }

    public final void k0(float f) {
        float a = o4f.a(f, 0.0f, 1.0f);
        kd kdVar = this.c;
        if (kdVar != null && this.w != null) {
            kdVar.setTranslationY((1.0f - a) * kdVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        m0();
        o0();
    }

    public final void l0() {
        cvb cvbVar = this.r;
        boolean z = cvbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            cvbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            bn bnVar = (bn) linkedHashMap.remove(-1L);
            if (bnVar != null) {
                bnVar.setRemoved(new kz1(this, bnVar, (byte) 20));
            }
            d0(bnVar);
            this.b.x(-1L, true);
            f0(false);
            this.h.setMaxLength(i);
            j0(this.Z, this.a, true);
        } else {
            cvbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                qa2 qa2Var = new qa2(this);
                qa2Var.cacheType = qm.f();
                qa2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, qa2Var);
                spannableString.setSpan(qa2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                f0(true);
                d0(qa2Var);
            } catch (Exception e) {
                cg4.g(e, true);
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
        layoutParams.height = bm.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = bm.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void n0() {
        if (this.c != null) {
            this.E.setColor(eyb.u0(eyb.X5, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void o0() {
        if (this.F == null) {
            return;
        }
        on0 on0Var = this.R;
        int X1 = bm.X1(on0Var != null ? on0Var.e : 0.0f, bm.M(72.0f), bm.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        yjc yjcVar = this.F;
        vw5 vw5Var = this.mSystemInsets;
        oh0.i(yjcVar, vw5Var.b, vw5Var.d, a.getCurrentActionBarHeight(), X1);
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
        mj7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        byte b = 0;
        if (M0 == null) {
            TLRPC.Chat Q = am7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().b4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new ka2(this, b));
            getNotificationCenter().b(this, sv7.a5);
            this.L.addAll(getMediaDataController().n);
            sv7.e().k(sv7.l1, 512);
            getNotificationCenter().b(this, sv7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        bm.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().U4(this.T, this.Z, i0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, sv7.a5);
        getNotificationCenter().n(this, sv7.A1);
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
                bm.g3(new ja2(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            cvb cvbVar = this.e;
            if (cvbVar == null || !(cvbVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            cvb cvbVar2 = this.e;
            cvbVar2.setBackgroundColor(eyb.v0(null, cvbVar2.e.h ? eyb.Z5 : eyb.Y5, false));
        } catch (Exception e) {
            cg4.g(e, true);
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
                pa2 pa2Var = new pa2(this, this, getParentActivity(), getResourceProvider(), eyb.u0(eyb.A6, getResourceProvider()));
                this.b = pa2Var;
                pa2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                gzb.h(eyb.X5, null, this.b);
                this.c.addView(this.b, j3f.e(-1, -2, 80));
                se0 se0Var = new se0(getParentActivity(), getResourceProvider());
                this.d = se0Var;
                se0Var.setOnBackspace(new ka2(this, b));
                this.c.addView(this.d, j3f.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.x((Long) obj, false);
                }
            }
            bm.g3(new vc((byte) 22), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
