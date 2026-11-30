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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a92 extends e implements hq7 {
    public final Paint E;
    public odc F;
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
    public fm0 R;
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
    public y82 b;
    public final s82 b0;
    public zc c;
    public jd0 d;
    public tob e;
    public fpb f;
    public x82 h;
    public wqa n;
    public tob r;
    public kec s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public a92(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().l4.b2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new s82(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void a0(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    public final void b0(hm hmVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(hmVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            hm[] hmVarArr = (hm[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), hm.class);
            for (hm hmVar2 : hmVarArr) {
                hmVar2.setAnimateChanges();
            }
        }
    }

    public final boolean c0(boolean z) {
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
            String M0 = xd6.M0(2131743482, "UnsavedChanges");
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131746126, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(xd6.M0(2131754201, "ApplyTheme"), new fd(this) { // from class: r82
                public final /* synthetic */ a92 b;

                {
                    this.b = this;
                }

                @Override // fd
                public final void u(id idVar2, int i) {
                    byte b3 = b2;
                    a92 a92Var = this.b;
                    switch (b3) {
                        case 0:
                            a92Var.s.performClick();
                            break;
                        default:
                            a92Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(xd6.M0(2131751363, null), new fd(this) { // from class: r82
                public final /* synthetic */ a92 b;

                {
                    this.b = this;
                }

                @Override // fd
                public final void u(id idVar2, int i) {
                    byte b3 = b;
                    a92 a92Var = this.b;
                    switch (b3) {
                        case 0:
                            a92Var.s.performClick();
                            break;
                        default:
                            a92Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (c0(true)) {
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
        this.simpleActionBar.setTitle(xd6.M0(2131746106, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 24));
        final byte b = 0;
        odc odcVar = new odc(this, new u82(this, b), null, null);
        this.F = odcVar;
        odcVar.setSections(true);
        this.F.setSectionsDrawBackground(true);
        st stVar = new st(this, context);
        stVar.setFocusableInTouchMode(true);
        stVar.requestFocus();
        tob tobVar = new tob(context);
        this.e = tobVar;
        tobVar.setHeight(56);
        tob tobVar2 = this.e;
        vsb.h(tobVar2.e.h ? xrb.f6 : xrb.e6, null, tobVar2);
        this.e.setTypeface(hl.o());
        this.e.d(xrb.g6, xrb.O6, xrb.P6, xrb.Q6, xrb.R6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: v82
            public final /* synthetic */ a92 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tob tobVar3;
                byte b2 = b;
                boolean z2 = false;
                byte b3 = 2;
                a92 a92Var = this.b;
                switch (b2) {
                    case 0:
                        if (a92Var.e.e.h && (tobVar3 = a92Var.r) != null && tobVar3.e.h) {
                            a92Var.j0();
                        }
                        if (!a92Var.e.e.h) {
                            z2 = a92Var.a;
                            b3 = 1;
                        }
                        a92Var.h0(b3, z2, true);
                        break;
                    case 1:
                        a92Var.j0();
                        break;
                    default:
                        if (!a92Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = a92Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = a92Var.Y;
                                if (i4 < i5) {
                                    n89.f(-a92Var.T, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            tob tobVar4 = a92Var.r;
                            Boolean valueOf = (tobVar4 == null || !a92Var.S.paid_media_allowed) ? null : Boolean.valueOf(tobVar4.e.h);
                            a92Var.s.setLoading(true);
                            a92Var.N = a92Var.Z;
                            ef7 messagesController = a92Var.getMessagesController();
                            long j = a92Var.T;
                            int i6 = a92Var.Z;
                            ArrayList g0 = a92Var.g0(false);
                            int i7 = a92Var.V;
                            a92Var.U = i7;
                            messagesController.T4(j, i6, g0, i7, valueOf, new t82(a92Var, b3), new s82(a92Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        fpb fpbVar = new fpb(12, this.resourceProvider, context);
        this.f = fpbVar;
        v86 textView = fpbVar.getTextView();
        int i4 = xrb.B6;
        vsb.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(xd6.M0(2131746128, null));
        oh5 oh5Var = new oh5(context);
        oh5Var.setText(xd6.M0(2131753744, null));
        vsb.h(xrb.d6, null, oh5Var);
        oh5Var.setTextSize(15.0f);
        oh5Var.setTopMargin(14);
        a0(oh5Var, false);
        trb resourceProvider = getResourceProvider();
        int i5 = this.O;
        x82 x82Var = new x82(this, context, resourceProvider, i5);
        this.h = x82Var;
        byte b2 = 3;
        x82Var.setOnFocused(new s82(this, b2));
        a0(this.h, false);
        fpb fpbVar2 = new fpb(12, this.resourceProvider, context);
        vsb.X(fpbVar2.getTextView(), i4, null);
        fpbVar2.setText(hl.O2(xd6.M0(2131746125, null), xrb.Xc, 0, new s82(this, (byte) 4), getResourceProvider()));
        a0(fpbVar2, true);
        oh5 oh5Var2 = new oh5(context, this.resourceProvider);
        oh5Var2.setText(xd6.M0(2131748413, null));
        a0(oh5Var2, false);
        this.n = new wqa(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.S;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().l4.s3.f();
            this.V = i;
            this.U = i;
        } else {
            i = chatFull.reactions_limit;
            this.V = i;
            this.U = i;
        }
        wqa wqaVar = this.n;
        int f = getMessagesController().l4.s3.f();
        vqa vqaVar = new vqa();
        vqaVar.a = 1;
        vqaVar.b = f;
        byte b3 = 5;
        vqaVar.e = new qja((byte) 5);
        wqaVar.d(i, vqaVar, new t82(this, b2));
        a0(this.n, false);
        fpb fpbVar3 = new fpb(12, this.resourceProvider, context);
        fpbVar3.setTopPadding(12);
        fpbVar3.setBottomPadding(16);
        fpbVar3.setText(xd6.M0(2131748412, null));
        a0(fpbVar3, true);
        if (chatFull.paid_media_allowed) {
            tob tobVar3 = new tob(context);
            this.r = tobVar3;
            tobVar3.f(xd6.M0(2131752375, null), false, false);
            a0(this.r, false);
            final byte b4 = 1;
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: v82
                public final /* synthetic */ a92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    tob tobVar32;
                    byte b22 = b4;
                    boolean z2 = false;
                    byte b32 = 2;
                    a92 a92Var = this.b;
                    switch (b22) {
                        case 0:
                            if (a92Var.e.e.h && (tobVar32 = a92Var.r) != null && tobVar32.e.h) {
                                a92Var.j0();
                            }
                            if (!a92Var.e.e.h) {
                                z2 = a92Var.a;
                                b32 = 1;
                            }
                            a92Var.h0(b32, z2, true);
                            break;
                        case 1:
                            a92Var.j0();
                            break;
                        default:
                            if (!a92Var.s.R) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = a92Var.X;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = a92Var.Y;
                                    if (i42 < i52) {
                                        n89.f(-a92Var.T, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                tob tobVar4 = a92Var.r;
                                Boolean valueOf = (tobVar4 == null || !a92Var.S.paid_media_allowed) ? null : Boolean.valueOf(tobVar4.e.h);
                                a92Var.s.setLoading(true);
                                a92Var.N = a92Var.Z;
                                ef7 messagesController = a92Var.getMessagesController();
                                long j = a92Var.T;
                                int i6 = a92Var.Z;
                                ArrayList g0 = a92Var.g0(false);
                                int i7 = a92Var.V;
                                a92Var.U = i7;
                                messagesController.T4(j, i6, g0, i7, valueOf, new t82(a92Var, b32), new s82(a92Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            fpb fpbVar4 = new fpb(12, this.resourceProvider, context);
            vsb.X(fpbVar4.getTextView(), i4, null);
            fpbVar4.setTopPadding(12);
            fpbVar4.setBottomPadding(70);
            fpbVar4.setText(hl.Y3(xd6.M0(2131752374, null), new s82(this, b3)));
            a0(fpbVar4, true);
        } else {
            fpbVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        vsb.s(this.x, xrb.a7, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, rwe.e(-1, -1, lq7.D1));
        kec kecVar = new kec(getResourceProvider(), context, true);
        this.s = kecVar;
        kecVar.f();
        kec kecVar2 = this.s;
        kecVar2.getClass();
        kecVar2.i(new SpannableStringBuilder(xd6.M0(2131746107, null)), false, true);
        kecVar2.m0 = new SpannableStringBuilder("l");
        gn2 gn2Var = new gn2(R.drawable.mini_switch_lock, 0);
        gn2Var.n = 1;
        kecVar2.m0.setSpan(gn2Var, 0, 1, 33);
        final byte b5 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: v82
            public final /* synthetic */ a92 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tob tobVar32;
                byte b22 = b5;
                boolean z2 = false;
                byte b32 = 2;
                a92 a92Var = this.b;
                switch (b22) {
                    case 0:
                        if (a92Var.e.e.h && (tobVar32 = a92Var.r) != null && tobVar32.e.h) {
                            a92Var.j0();
                        }
                        if (!a92Var.e.e.h) {
                            z2 = a92Var.a;
                            b32 = 1;
                        }
                        a92Var.h0(b32, z2, true);
                        break;
                    case 1:
                        a92Var.j0();
                        break;
                    default:
                        if (!a92Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = a92Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = a92Var.Y;
                                if (i42 < i52) {
                                    n89.f(-a92Var.T, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            tob tobVar4 = a92Var.r;
                            Boolean valueOf = (tobVar4 == null || !a92Var.S.paid_media_allowed) ? null : Boolean.valueOf(tobVar4.e.h);
                            a92Var.s.setLoading(true);
                            a92Var.N = a92Var.Z;
                            ef7 messagesController = a92Var.getMessagesController();
                            long j = a92Var.T;
                            int i6 = a92Var.Z;
                            ArrayList g0 = a92Var.g0(false);
                            int i7 = a92Var.V;
                            a92Var.U = i7;
                            messagesController.T4(j, i6, g0, i7, valueOf, new t82(a92Var, b32), new s82(a92Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        stVar.addView(this.F);
        stVar.addView(this.w, rwe.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, rwe.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        k0();
        zc zcVar = new zc(this, context);
        this.c = zcVar;
        zcVar.setVisibility(4);
        stVar.addView(this.c, rwe.e(-1, -2, 80));
        this.R = new fm0(0, new pdd((Object) this, (byte) 20), v43.f, 350L, false);
        l0();
        m0();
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
                            y82 y82Var = this.b;
                            i3 = i7;
                            hm e = n89.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                            linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                            arrayList.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                            SpannableString spannableString = new SpannableString("e");
                            arrayList2 = arrayList6;
                            spannableString.setSpan(e, 0, spannableString.length(), 33);
                            spannableStringBuilder2.append((CharSequence) spannableString);
                            if (y82Var != null) {
                                y82Var.x(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                            n89.a(tL_availableReaction, linkedHashMap4, arrayList5, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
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
                h0(1, this.a, false);
                z = true;
                i2 = 2;
            } else {
                linkedHashMap = linkedHashMap4;
                ArrayList arrayList7 = arrayList5;
                boolean z3 = chatReactions instanceof TLRPC.TL_chatReactionsNone;
                if (z3 && chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                    i2 = 2;
                    h0(2, this.a, false);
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
                        n89.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList8, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
                    h0(2, this.a, false);
                } else {
                    i2 = 2;
                }
            }
            this.e.f(xd6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
            this.h.J();
            if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                j0();
            }
            this.K.putAll(linkedHashMap);
            this.M = this.a;
            this.N = this.Z;
            this.fragmentView = stVar;
            return stVar;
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
            n89.a((TLRPC.TL_availableReaction) obj2, linkedHashMap2, arrayList9, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
        h0(0, this.a, false);
        i2 = 2;
        linkedHashMap = linkedHashMap2;
        z = true;
        this.e.f(xd6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
        this.h.J();
        if (chatFull.paid_media_allowed) {
            j0();
        }
        this.K.putAll(linkedHashMap);
        this.M = this.a;
        this.N = this.Z;
        this.fragmentView = stVar;
        return stVar;
    }

    public final void d0(boolean z) {
        if (this.X == null) {
            return;
        }
        if (this.Z == 0) {
            this.Z = 1;
        }
        int size = g0(true).size();
        this.Y = size;
        if (this.X.level >= size) {
            this.s.g(null, true);
            return;
        }
        if (z) {
            e31.b0(this).Q(R.raw.chats_infotip, 36, hl.T2(xd6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
        }
        this.s.setLvlRequiredState(this.Y);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.y1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            zm5 zm5Var = this.parentLayout;
            if (zm5Var == null || zm5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    public final void e0() {
        if (this.P) {
            this.P = false;
            if (!Build.MODEL.toLowerCase().startsWith("zte") || Build.VERSION.SDK_INT > 28) {
                this.h.clearFocus();
            } else {
                this.F.setFocusableInTouchMode(true);
                this.F.requestFocus();
            }
            lq7.e().k(lq7.j1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    public final boolean f0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        hm[] hmVarArr = (hm[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, hm.class);
        for (hm hmVar : hmVarArr) {
            this.I.remove(Long.valueOf(hmVar.documentId));
            this.J.remove(Long.valueOf(hmVar.documentId));
            this.b.A(Long.valueOf(hmVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        d0(false);
        return true;
    }

    public final ArrayList g0(boolean z) {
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
    public final ra9 getListViewForSimpleGlass() {
        return this.F;
    }

    public final void h0(int i, boolean z, boolean z2) {
        if (this.Z == i && this.a == z) {
            return;
        }
        this.a = z;
        byte b = 1;
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int w0 = xrb.w0(null, z3 ? xrb.f6 : xrb.e6, false);
        tob tobVar = this.e;
        if (!z2) {
            vsb.h(z3 ? xrb.f6 : xrb.e6, null, tobVar);
        } else if (z3) {
            tobVar.b(w0, true);
        } else {
            tobVar.setBackgroundColorAnimatedReverse(w0);
        }
        this.Z = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(false);
                return;
            } else {
                e0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43.f).setListener(new lb1((Object) this, (byte) 20)).start();
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.F.g3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(v43.f).start();
            this.F.post(new s82(this, b));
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
                    n89.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.O) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.J();
                e4a e4aVar = this.b.q0;
                if (e4aVar != null) {
                    e4aVar.f();
                }
                d0(false);
            }
        }
    }

    public final void i0(float f) {
        float a = xxe.a(f, 0.0f, 1.0f);
        zc zcVar = this.c;
        if (zcVar != null && this.w != null) {
            zcVar.setTranslationY((1.0f - a) * zcVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        k0();
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        tob tobVar = this.r;
        boolean z = tobVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            tobVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            hm hmVar = (hm) linkedHashMap.remove(-1L);
            if (hmVar != null) {
                hmVar.setRemoved(new gy1(this, hmVar, (byte) 22));
            }
            b0(hmVar);
            this.b.x(-1L, true);
            d0(false);
            this.h.setMaxLength(i);
            h0(this.Z, this.a, true);
        } else {
            tobVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                z82 z82Var = new z82(this);
                z82Var.cacheType = wl.f();
                z82Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, z82Var);
                spannableString.setSpan(z82Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                d0(true);
                b0(z82Var);
            } catch (Exception e) {
                ed4.g(e, true);
            }
            h0(this.Z, true, true);
        }
        this.h.k(true);
    }

    public final void k0() {
        if (this.w == null || this.s == null) {
            return;
        }
        fm0 fm0Var = this.R;
        int round = Math.round((1.0f - (fm0Var != null ? fm0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = hl.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = hl.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void l0() {
        if (this.c != null) {
            this.E.setColor(xrb.v0(xrb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void m0() {
        if (this.F == null) {
            return;
        }
        fm0 fm0Var = this.R;
        int V1 = hl.V1(fm0Var != null ? fm0Var.e : 0.0f, hl.M(72.0f), hl.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        odc odcVar = this.F;
        os5 os5Var = this.mSystemInsets;
        eg0.g(odcVar, os5Var.b, os5Var.d, a.getCurrentActionBarHeight(), V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.P) {
            if (z) {
                e0();
                return false;
            }
        } else if (!c0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ef7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        byte b = 0;
        if (M0 == null) {
            TLRPC.Chat Q = uh7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().a4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new t82(this, b));
            getNotificationCenter().b(this, lq7.Y4);
            this.L.addAll(getMediaDataController().n);
            lq7.e().k(lq7.j1, 512);
            getNotificationCenter().b(this, lq7.y1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hl.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().T4(this.T, this.Z, g0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, lq7.Y4);
        getNotificationCenter().n(this, lq7.y1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        k0();
        l0();
        m0();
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
                this.h.K(false);
                hl.e3(new s82(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            tob tobVar = this.e;
            if (tobVar == null || !(tobVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            tob tobVar2 = this.e;
            tobVar2.setBackgroundColor(xrb.w0(null, tobVar2.e.h ? xrb.f6 : xrb.e6, false));
        } catch (Exception e) {
            ed4.g(e, true);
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
                y82 y82Var = new y82(this, this, getParentActivity(), getResourceProvider(), xrb.v0(xrb.G6, getResourceProvider()));
                this.b = y82Var;
                y82Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                vsb.h(xrb.d6, null, this.b);
                this.c.addView(this.b, rwe.e(-1, -2, 80));
                jd0 jd0Var = new jd0(getParentActivity(), getResourceProvider());
                this.d = jd0Var;
                jd0Var.setOnBackspace(new t82(this, b));
                this.c.addView(this.d, rwe.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.x((Long) obj, false);
                }
            }
            hl.e3(new kc((byte) 22), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
