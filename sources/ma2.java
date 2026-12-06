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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ma2 extends e implements ut7 {
    public final Paint E;
    public mhc F;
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
    public in0 R;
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
    public ka2 b;
    public final ea2 b0;
    public ld c;
    public me0 d;
    public osb e;
    public atb f;
    public ja2 h;
    public pua n;
    public osb r;
    public iic s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public ma2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().n4.d2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new ea2(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void b0(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    public final void c0(um umVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(umVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            um[] umVarArr = (um[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), um.class);
            for (um umVar2 : umVarArr) {
                umVar2.setAnimateChanges();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (d0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03fb A[EDGE_INSN: B:54:0x03fb->B:55:0x03fb BREAK  A[LOOP:1: B:42:0x0357->B:53:0x0357], SYNTHETIC] */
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
        this.simpleActionBar.setTitle(fg6.M0(2131746062, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 23));
        final byte b = 0;
        mhc mhcVar = new mhc(this, new ga2(this, b), null, null);
        this.F = mhcVar;
        mhcVar.setSections(true);
        this.F.setSectionsDrawBackground(true);
        ku kuVar = new ku(this, context);
        kuVar.setFocusableInTouchMode(true);
        kuVar.requestFocus();
        osb osbVar = new osb(context);
        this.e = osbVar;
        osbVar.setHeight(56);
        osb osbVar2 = this.e;
        qwb.h(osbVar2.e.h ? svb.f6 : svb.e6, null, osbVar2);
        this.e.setTypeface(ul.o());
        this.e.d(svb.g6, svb.O6, svb.P6, svb.Q6, svb.R6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: ha2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                osb osbVar3;
                byte b2 = b;
                boolean z2 = false;
                byte b3 = 2;
                ma2 ma2Var = this.b;
                switch (b2) {
                    case 0:
                        if (ma2Var.e.e.h && (osbVar3 = ma2Var.r) != null && osbVar3.e.h) {
                            ma2Var.k0();
                        }
                        if (!ma2Var.e.e.h) {
                            z2 = ma2Var.a;
                            b3 = 1;
                        }
                        ma2Var.i0(b3, z2, true);
                        break;
                    case 1:
                        ma2Var.k0();
                        break;
                    default:
                        if (!ma2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ma2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = ma2Var.Y;
                                if (i4 < i5) {
                                    zb9.f(-ma2Var.T, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            osb osbVar4 = ma2Var.r;
                            Boolean valueOf = (osbVar4 == null || !ma2Var.S.paid_media_allowed) ? null : Boolean.valueOf(osbVar4.e.h);
                            ma2Var.s.setLoading(true);
                            ma2Var.N = ma2Var.Z;
                            qh7 messagesController = ma2Var.getMessagesController();
                            long j = ma2Var.T;
                            int i6 = ma2Var.Z;
                            ArrayList h0 = ma2Var.h0(false);
                            int i7 = ma2Var.V;
                            ma2Var.U = i7;
                            messagesController.U4(j, i6, h0, i7, valueOf, new fa2(ma2Var, b3), new ea2(ma2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        atb atbVar = new atb(12, this.resourceProvider, context);
        this.f = atbVar;
        db6 textView = atbVar.getTextView();
        int i4 = svb.B6;
        qwb.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(fg6.M0(2131746084, null));
        vj5 vj5Var = new vj5(context);
        vj5Var.setText(fg6.M0(2131753744, null));
        qwb.h(svb.d6, null, vj5Var);
        vj5Var.setTextSize(15.0f);
        vj5Var.setTopMargin(14);
        b0(vj5Var, false);
        nvb resourceProvider = getResourceProvider();
        int i5 = this.O;
        ja2 ja2Var = new ja2(this, context, resourceProvider, i5);
        this.h = ja2Var;
        byte b2 = 3;
        ja2Var.setOnFocused(new ea2(this, b2));
        b0(this.h, false);
        atb atbVar2 = new atb(12, this.resourceProvider, context);
        qwb.X(atbVar2.getTextView(), i4, null);
        atbVar2.setText(ul.P2(fg6.M0(2131746081, null), svb.Xc, 0, new ea2(this, (byte) 4), getResourceProvider()));
        b0(atbVar2, true);
        vj5 vj5Var2 = new vj5(context, this.resourceProvider);
        vj5Var2.setText(fg6.M0(2131748411, null));
        b0(vj5Var2, false);
        this.n = new pua(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.S;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().n4.u3.f();
            this.V = i;
            this.U = i;
        } else {
            i = chatFull.reactions_limit;
            this.V = i;
            this.U = i;
        }
        pua puaVar = this.n;
        int f = getMessagesController().n4.u3.f();
        oua ouaVar = new oua();
        ouaVar.a = 1;
        ouaVar.b = f;
        ouaVar.e = new dma((byte) 8);
        puaVar.d(i, ouaVar, new fa2(this, b2));
        b0(this.n, false);
        atb atbVar3 = new atb(12, this.resourceProvider, context);
        atbVar3.setTopPadding(12);
        atbVar3.setBottomPadding(16);
        atbVar3.setText(fg6.M0(2131748410, null));
        b0(atbVar3, true);
        if (chatFull.paid_media_allowed) {
            osb osbVar3 = new osb(context);
            this.r = osbVar3;
            osbVar3.f(fg6.M0(2131752376, null), false, false);
            b0(this.r, false);
            final byte b3 = 1;
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ha2
                public final /* synthetic */ ma2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    osb osbVar32;
                    byte b22 = b3;
                    boolean z2 = false;
                    byte b32 = 2;
                    ma2 ma2Var = this.b;
                    switch (b22) {
                        case 0:
                            if (ma2Var.e.e.h && (osbVar32 = ma2Var.r) != null && osbVar32.e.h) {
                                ma2Var.k0();
                            }
                            if (!ma2Var.e.e.h) {
                                z2 = ma2Var.a;
                                b32 = 1;
                            }
                            ma2Var.i0(b32, z2, true);
                            break;
                        case 1:
                            ma2Var.k0();
                            break;
                        default:
                            if (!ma2Var.s.R) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ma2Var.X;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = ma2Var.Y;
                                    if (i42 < i52) {
                                        zb9.f(-ma2Var.T, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                osb osbVar4 = ma2Var.r;
                                Boolean valueOf = (osbVar4 == null || !ma2Var.S.paid_media_allowed) ? null : Boolean.valueOf(osbVar4.e.h);
                                ma2Var.s.setLoading(true);
                                ma2Var.N = ma2Var.Z;
                                qh7 messagesController = ma2Var.getMessagesController();
                                long j = ma2Var.T;
                                int i6 = ma2Var.Z;
                                ArrayList h0 = ma2Var.h0(false);
                                int i7 = ma2Var.V;
                                ma2Var.U = i7;
                                messagesController.U4(j, i6, h0, i7, valueOf, new fa2(ma2Var, b32), new ea2(ma2Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            atb atbVar4 = new atb(12, this.resourceProvider, context);
            qwb.X(atbVar4.getTextView(), i4, null);
            atbVar4.setTopPadding(12);
            atbVar4.setBottomPadding(70);
            atbVar4.setText(ul.Z3(fg6.M0(2131752375, null), new ea2(this, (byte) 5)));
            b0(atbVar4, true);
        } else {
            atbVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        qwb.s(this.x, svb.a7, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, n0f.e(-1, -1, yt7.D1));
        iic iicVar = new iic(getResourceProvider(), context, true);
        this.s = iicVar;
        iicVar.f();
        iic iicVar2 = this.s;
        iicVar2.getClass();
        iicVar2.i(new SpannableStringBuilder(fg6.M0(2131746063, null)), false, true);
        iicVar2.m0 = new SpannableStringBuilder("l");
        ro2 ro2Var = new ro2(R.drawable.mini_switch_lock, 0);
        ro2Var.n = 1;
        iicVar2.m0.setSpan(ro2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: ha2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                osb osbVar32;
                byte b22 = b4;
                boolean z2 = false;
                byte b32 = 2;
                ma2 ma2Var = this.b;
                switch (b22) {
                    case 0:
                        if (ma2Var.e.e.h && (osbVar32 = ma2Var.r) != null && osbVar32.e.h) {
                            ma2Var.k0();
                        }
                        if (!ma2Var.e.e.h) {
                            z2 = ma2Var.a;
                            b32 = 1;
                        }
                        ma2Var.i0(b32, z2, true);
                        break;
                    case 1:
                        ma2Var.k0();
                        break;
                    default:
                        if (!ma2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ma2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = ma2Var.Y;
                                if (i42 < i52) {
                                    zb9.f(-ma2Var.T, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            osb osbVar4 = ma2Var.r;
                            Boolean valueOf = (osbVar4 == null || !ma2Var.S.paid_media_allowed) ? null : Boolean.valueOf(osbVar4.e.h);
                            ma2Var.s.setLoading(true);
                            ma2Var.N = ma2Var.Z;
                            qh7 messagesController = ma2Var.getMessagesController();
                            long j = ma2Var.T;
                            int i6 = ma2Var.Z;
                            ArrayList h0 = ma2Var.h0(false);
                            int i7 = ma2Var.V;
                            ma2Var.U = i7;
                            messagesController.U4(j, i6, h0, i7, valueOf, new fa2(ma2Var, b32), new ea2(ma2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        kuVar.addView(this.F);
        kuVar.addView(this.w, n0f.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, n0f.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        l0();
        ld ldVar = new ld(this, context);
        this.c = ldVar;
        ldVar.setVisibility(4);
        kuVar.addView(this.c, n0f.e(-1, -2, 80));
        this.R = new in0(0, new bu9((Object) this, (byte) 15), n63.f, 350L, false);
        m0();
        n0();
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
                            ka2 ka2Var = this.b;
                            i3 = i7;
                            um e = zb9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                            linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                            arrayList.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                            SpannableString spannableString = new SpannableString("e");
                            arrayList2 = arrayList6;
                            spannableString.setSpan(e, 0, spannableString.length(), 33);
                            spannableStringBuilder2.append((CharSequence) spannableString);
                            if (ka2Var != null) {
                                ka2Var.x(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                            zb9.a(tL_availableReaction, linkedHashMap4, arrayList5, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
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
                i0(1, this.a, false);
                z = true;
                i2 = 2;
            } else {
                linkedHashMap = linkedHashMap4;
                ArrayList arrayList7 = arrayList5;
                boolean z3 = chatReactions instanceof TLRPC.TL_chatReactionsNone;
                if (z3 && chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                    i2 = 2;
                    i0(2, this.a, false);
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
                        zb9.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList8, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
                    i0(2, this.a, false);
                } else {
                    i2 = 2;
                }
            }
            this.e.f(fg6.M0(2131751111, null), (this.Z == i2 || this.a) ? z : false, false);
            this.h.K();
            if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                k0();
            }
            this.K.putAll(linkedHashMap);
            this.M = this.a;
            this.N = this.Z;
            this.fragmentView = kuVar;
            return kuVar;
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
            zb9.a((TLRPC.TL_availableReaction) obj2, linkedHashMap2, arrayList9, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
        i0(0, this.a, false);
        i2 = 2;
        linkedHashMap = linkedHashMap2;
        z = true;
        this.e.f(fg6.M0(2131751111, null), (this.Z == i2 || this.a) ? z : false, false);
        this.h.K();
        if (chatFull.paid_media_allowed) {
            k0();
        }
        this.K.putAll(linkedHashMap);
        this.M = this.a;
        this.N = this.Z;
        this.fragmentView = kuVar;
        return kuVar;
    }

    public final boolean d0(boolean z) {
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
            String M0 = fg6.M0(2131743432, "UnsavedChanges");
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131746082, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(fg6.M0(2131754201, "ApplyTheme"), new td(this) { // from class: da2
                public final /* synthetic */ ma2 b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar2, int i) {
                    byte b3 = b2;
                    ma2 ma2Var = this.b;
                    switch (b3) {
                        case 0:
                            ma2Var.s.performClick();
                            break;
                        default:
                            ma2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(fg6.M0(2131751364, null), new td(this) { // from class: da2
                public final /* synthetic */ ma2 b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar2, int i) {
                    byte b3 = b;
                    ma2 ma2Var = this.b;
                    switch (b3) {
                        case 0:
                            ma2Var.s.performClick();
                            break;
                        default:
                            ma2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.A1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            fp5 fp5Var = this.parentLayout;
            if (fp5Var == null || fp5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    public final void e0(boolean z) {
        if (this.X == null) {
            return;
        }
        if (this.Z == 0) {
            this.Z = 1;
        }
        int size = h0(true).size();
        this.Y = size;
        if (this.X.level >= size) {
            this.s.g(null, true);
            return;
        }
        if (z) {
            h41.b0(this).Q(R.raw.chats_infotip, 36, ul.U2(fg6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
        }
        this.s.setLvlRequiredState(this.Y);
    }

    public final void f0() {
        if (this.P) {
            this.P = false;
            if (!Build.MODEL.toLowerCase().startsWith("zte") || Build.VERSION.SDK_INT > 28) {
                this.h.clearFocus();
            } else {
                this.F.setFocusableInTouchMode(true);
                this.F.requestFocus();
            }
            yt7.e().k(yt7.l1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    public final boolean g0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        um[] umVarArr = (um[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, um.class);
        for (um umVar : umVarArr) {
            this.I.remove(Long.valueOf(umVar.documentId));
            this.J.remove(Long.valueOf(umVar.documentId));
            this.b.A(Long.valueOf(umVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        e0(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.F;
    }

    public final ArrayList h0(boolean z) {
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

    public final void i0(int i, boolean z, boolean z2) {
        if (this.Z == i && this.a == z) {
            return;
        }
        this.a = z;
        byte b = 1;
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int x0 = svb.x0(null, z3 ? svb.f6 : svb.e6, false);
        osb osbVar = this.e;
        if (!z2) {
            qwb.h(z3 ? svb.f6 : svb.e6, null, osbVar);
        } else if (z3) {
            osbVar.b(x0, true);
        } else {
            osbVar.setBackgroundColorAnimatedReverse(x0);
        }
        this.Z = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.F.h3.O(false);
                return;
            } else {
                f0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63.f).setListener(new f91((Object) this, (byte) 22)).start();
                this.h.setFocusableInTouchMode(false);
                this.F.h3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.F.h3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(n63.f).start();
            this.F.post(new ea2(this, b));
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
                    zb9.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.O) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                q7a q7aVar = this.b.q0;
                if (q7aVar != null) {
                    q7aVar.f();
                }
                e0(false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(float f) {
        float a = t1f.a(f, 0.0f, 1.0f);
        ld ldVar = this.c;
        if (ldVar != null && this.w != null) {
            ldVar.setTranslationY((1.0f - a) * ldVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        l0();
        n0();
    }

    public final void k0() {
        osb osbVar = this.r;
        boolean z = osbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            osbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            um umVar = (um) linkedHashMap.remove(-1L);
            if (umVar != null) {
                umVar.setRemoved(new kz1(this, umVar, (byte) 21));
            }
            c0(umVar);
            this.b.x(-1L, true);
            e0(false);
            this.h.setMaxLength(i);
            i0(this.Z, this.a, true);
        } else {
            osbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                la2 la2Var = new la2(this);
                la2Var.cacheType = jm.f();
                la2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, la2Var);
                spannableString.setSpan(la2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                e0(true);
                c0(la2Var);
            } catch (Exception e) {
                if4.g(e, true);
            }
            i0(this.Z, true, true);
        }
        this.h.k(true);
    }

    public final void l0() {
        if (this.w == null || this.s == null) {
            return;
        }
        in0 in0Var = this.R;
        int round = Math.round((1.0f - (in0Var != null ? in0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = ul.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = ul.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void m0() {
        if (this.c != null) {
            this.E.setColor(svb.w0(svb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void n0() {
        if (this.F == null) {
            return;
        }
        in0 in0Var = this.R;
        int W1 = ul.W1(in0Var != null ? in0Var.e : 0.0f, ul.M(72.0f), ul.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        mhc mhcVar = this.F;
        uu5 uu5Var = this.mSystemInsets;
        hh0.i(mhcVar, uu5Var.b, uu5Var.d, a.getCurrentActionBarHeight(), W1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.P) {
            if (z) {
                f0();
                return false;
            }
        } else if (!d0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        qh7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        byte b = 0;
        if (M0 == null) {
            TLRPC.Chat Q = gk7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().b4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new fa2(this, b));
            getNotificationCenter().b(this, yt7.a5);
            this.L.addAll(getMediaDataController().n);
            yt7.e().k(yt7.l1, 512);
            getNotificationCenter().b(this, yt7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ul.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().U4(this.T, this.Z, h0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, yt7.a5);
        getNotificationCenter().n(this, yt7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        l0();
        m0();
        n0();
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
                ul.f3(new ea2(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            osb osbVar = this.e;
            if (osbVar == null || !(osbVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            osb osbVar2 = this.e;
            osbVar2.setBackgroundColor(svb.x0(null, osbVar2.e.h ? svb.f6 : svb.e6, false));
        } catch (Exception e) {
            if4.g(e, true);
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
                ka2 ka2Var = new ka2(this, this, getParentActivity(), getResourceProvider(), svb.w0(svb.G6, getResourceProvider()));
                this.b = ka2Var;
                ka2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                qwb.h(svb.d6, null, this.b);
                this.c.addView(this.b, n0f.e(-1, -2, 80));
                me0 me0Var = new me0(getParentActivity(), getResourceProvider());
                this.d = me0Var;
                me0Var.setOnBackspace(new fa2(this, b));
                this.c.addView(this.d, n0f.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.x((Long) obj, false);
                }
            }
            ul.f3(new uc((byte) 22), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
