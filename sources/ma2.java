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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ma2 extends e implements ax7 {
    public final Paint H;
    public l8f I;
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
    public final dxb V;
    public final long W;
    public int X;
    public int Y;
    public bxb Z;
    public boolean a;
    public ujd a0;
    public ka2 b;
    public int b0;
    public ie c;
    public int c0;
    public if0 d;
    public boolean d0;
    public tie e;
    public final ea2 e0;
    public fje f;
    public ja2 h;
    public zwa n;
    public tie r;
    public i9f s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public ma2(long j, dxb dxbVar) {
        super(null);
        this.H = new Paint();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new LinkedHashMap();
        this.M = new ArrayList();
        this.N = new LinkedHashMap();
        this.O = new ArrayList();
        this.R = getMessagesController().r4.k2.f();
        this.S = false;
        this.c0 = -1;
        this.e0 = new ea2(this, (byte) 1);
        this.W = j;
        this.V = dxbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (l0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03d0 A[EDGE_INSN: B:54:0x03d0->B:55:0x03d0 BREAK  A[LOOP:1: B:42:0x033b->B:53:0x033b], SYNTHETIC] */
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
        this.simpleActionBar.setTitle(fj6.M0(2131745918, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 24));
        final byte b2 = 0;
        l8f l8fVar = new l8f(this, new ga2(this, b2), null, null);
        this.I = l8fVar;
        l8fVar.setSections(true);
        this.I.setSectionsDrawBackground(true);
        p8a p8aVar = new p8a(this, context);
        p8aVar.setFocusableInTouchMode(true);
        p8aVar.requestFocus();
        tie tieVar = new tie(context);
        this.e = tieVar;
        tieVar.setHeight(56);
        tie tieVar2 = this.e;
        ane.h(tieVar2.e.h ? yle.Z5 : yle.Y5, null, tieVar2);
        this.e.setTypeface(nm.o());
        this.e.d(yle.a6, yle.I6, yle.J6, yle.K6, yle.L6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: ha2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tie tieVar3;
                byte b3 = b2;
                byte b4 = 2;
                boolean z2 = false;
                ma2 ma2Var = this.b;
                switch (b3) {
                    case 0:
                        if (ma2Var.e.e.h && (tieVar3 = ma2Var.r) != null && tieVar3.e.h) {
                            ma2Var.s0();
                        }
                        if (!ma2Var.e.e.h) {
                            z2 = ma2Var.a;
                            b4 = 1;
                        }
                        ma2Var.q0(b4, z2, true);
                        break;
                    case 1:
                        ma2Var.s0();
                        break;
                    default:
                        if (!ma2Var.s.U) {
                            ujd ujdVar = ma2Var.a0;
                            if (ujdVar != null) {
                                int i4 = ujdVar.level;
                                int i5 = ma2Var.b0;
                                if (i4 < i5) {
                                    df9.f(-ma2Var.W, i5, ujdVar);
                                    break;
                                }
                            }
                            tie tieVar4 = ma2Var.r;
                            Boolean valueOf = (tieVar4 == null || !ma2Var.V.paid_media_allowed) ? null : Boolean.valueOf(tieVar4.e.h);
                            ma2Var.s.setLoading(true);
                            ma2Var.Q = ma2Var.c0;
                            mk7 messagesController = ma2Var.getMessagesController();
                            long j = ma2Var.W;
                            int i6 = ma2Var.c0;
                            ArrayList p0 = ma2Var.p0(false);
                            int i7 = ma2Var.Y;
                            ma2Var.X = i7;
                            messagesController.Y4(j, i6, p0, i7, valueOf, new fa2(ma2Var, b4), new ea2(ma2Var, (byte) 3));
                            break;
                        }
                        break;
                }
            }
        });
        fje fjeVar = new fje(12, this.resourceProvider, context);
        this.f = fjeVar;
        od6 textView = fjeVar.getTextView();
        int i4 = yle.v6;
        ane.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(fj6.M0(2131745940, null));
        bm5 bm5Var = new bm5(context);
        bm5Var.setText(fj6.M0(2131753713, null));
        ane.h(yle.X5, null, bm5Var);
        bm5Var.setTextSize(15.0f);
        bm5Var.setTopMargin(14);
        j0(bm5Var, false);
        ule resourceProvider = getResourceProvider();
        int i5 = this.R;
        ja2 ja2Var = new ja2(this, context, resourceProvider, i5);
        this.h = ja2Var;
        ja2Var.setOnFocused(new ea2(this, (byte) 4));
        j0(this.h, false);
        fje fjeVar2 = new fje(12, this.resourceProvider, context);
        ane.X(fjeVar2.getTextView(), i4, null);
        fjeVar2.setText(nm.S2(fj6.M0(2131745937, null), yle.Rc, 0, new ea2(this, (byte) 5), getResourceProvider()));
        j0(fjeVar2, true);
        bm5 bm5Var2 = new bm5(context, this.resourceProvider);
        bm5Var2.setText(fj6.M0(2131748273, null));
        j0(bm5Var2, false);
        this.n = new zwa(context, this.resourceProvider);
        dxb dxbVar = this.V;
        if (!(dxbVar instanceof yxb) ? (dxbVar.flags2 & TLObject.FLAG_13) != 0 : (dxbVar.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().r4.B3.f();
            this.Y = i;
            this.X = i;
        } else {
            i = dxbVar.reactions_limit;
            this.Y = i;
            this.X = i;
        }
        zwa zwaVar = this.n;
        int f = getMessagesController().r4.B3.f();
        ywa ywaVar = new ywa();
        ywaVar.a = 1;
        ywaVar.b = f;
        ywaVar.e = new xha((byte) 15);
        zwaVar.d(i, ywaVar, new fa2(this, (byte) 3));
        j0(this.n, false);
        fje fjeVar3 = new fje(12, this.resourceProvider, context);
        fjeVar3.setTopPadding(12);
        fjeVar3.setBottomPadding(16);
        fjeVar3.setText(fj6.M0(2131748272, null));
        j0(fjeVar3, true);
        if (dxbVar.paid_media_allowed) {
            tie tieVar3 = new tie(context);
            this.r = tieVar3;
            tieVar3.f(fj6.M0(2131752342, null), false, false);
            j0(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ha2
                public final /* synthetic */ ma2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    tie tieVar32;
                    byte b3 = b;
                    byte b4 = 2;
                    boolean z2 = false;
                    ma2 ma2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ma2Var.e.e.h && (tieVar32 = ma2Var.r) != null && tieVar32.e.h) {
                                ma2Var.s0();
                            }
                            if (!ma2Var.e.e.h) {
                                z2 = ma2Var.a;
                                b4 = 1;
                            }
                            ma2Var.q0(b4, z2, true);
                            break;
                        case 1:
                            ma2Var.s0();
                            break;
                        default:
                            if (!ma2Var.s.U) {
                                ujd ujdVar = ma2Var.a0;
                                if (ujdVar != null) {
                                    int i42 = ujdVar.level;
                                    int i52 = ma2Var.b0;
                                    if (i42 < i52) {
                                        df9.f(-ma2Var.W, i52, ujdVar);
                                        break;
                                    }
                                }
                                tie tieVar4 = ma2Var.r;
                                Boolean valueOf = (tieVar4 == null || !ma2Var.V.paid_media_allowed) ? null : Boolean.valueOf(tieVar4.e.h);
                                ma2Var.s.setLoading(true);
                                ma2Var.Q = ma2Var.c0;
                                mk7 messagesController = ma2Var.getMessagesController();
                                long j = ma2Var.W;
                                int i6 = ma2Var.c0;
                                ArrayList p0 = ma2Var.p0(false);
                                int i7 = ma2Var.Y;
                                ma2Var.X = i7;
                                messagesController.Y4(j, i6, p0, i7, valueOf, new fa2(ma2Var, b4), new ea2(ma2Var, (byte) 3));
                                break;
                            }
                            break;
                    }
                }
            });
            fje fjeVar4 = new fje(12, this.resourceProvider, context);
            ane.X(fjeVar4.getTextView(), i4, null);
            fjeVar4.setTopPadding(12);
            fjeVar4.setBottomPadding(70);
            fjeVar4.setText(nm.d4(fj6.M0(2131752341, null), new ea2(this, (byte) 6)));
            j0(fjeVar4, true);
        } else {
            fjeVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        ane.s(this.x, yle.U6, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, euh.e(-1, -1, ex7.D1));
        i9f i9fVar = new i9f(getResourceProvider(), context, true);
        this.s = i9fVar;
        i9fVar.f();
        i9f i9fVar2 = this.s;
        i9fVar2.getClass();
        i9fVar2.i(new SpannableStringBuilder(fj6.M0(2131745919, null)), false, true);
        i9fVar2.p0 = new SpannableStringBuilder("l");
        to2 to2Var = new to2(R.drawable.mini_switch_lock, 0);
        to2Var.n = 1;
        i9fVar2.p0.setSpan(to2Var, 0, 1, 33);
        final byte b3 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: ha2
            public final /* synthetic */ ma2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tie tieVar32;
                byte b32 = b3;
                byte b4 = 2;
                boolean z2 = false;
                ma2 ma2Var = this.b;
                switch (b32) {
                    case 0:
                        if (ma2Var.e.e.h && (tieVar32 = ma2Var.r) != null && tieVar32.e.h) {
                            ma2Var.s0();
                        }
                        if (!ma2Var.e.e.h) {
                            z2 = ma2Var.a;
                            b4 = 1;
                        }
                        ma2Var.q0(b4, z2, true);
                        break;
                    case 1:
                        ma2Var.s0();
                        break;
                    default:
                        if (!ma2Var.s.U) {
                            ujd ujdVar = ma2Var.a0;
                            if (ujdVar != null) {
                                int i42 = ujdVar.level;
                                int i52 = ma2Var.b0;
                                if (i42 < i52) {
                                    df9.f(-ma2Var.W, i52, ujdVar);
                                    break;
                                }
                            }
                            tie tieVar4 = ma2Var.r;
                            Boolean valueOf = (tieVar4 == null || !ma2Var.V.paid_media_allowed) ? null : Boolean.valueOf(tieVar4.e.h);
                            ma2Var.s.setLoading(true);
                            ma2Var.Q = ma2Var.c0;
                            mk7 messagesController = ma2Var.getMessagesController();
                            long j = ma2Var.W;
                            int i6 = ma2Var.c0;
                            ArrayList p0 = ma2Var.p0(false);
                            int i7 = ma2Var.Y;
                            ma2Var.X = i7;
                            messagesController.Y4(j, i6, p0, i7, valueOf, new fa2(ma2Var, b4), new ea2(ma2Var, (byte) 3));
                            break;
                        }
                        break;
                }
            }
        });
        p8aVar.addView(this.I);
        p8aVar.addView(this.w, euh.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, euh.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        t0();
        ie ieVar = new ie(this, context);
        this.c = ieVar;
        ieVar.setVisibility(4);
        p8aVar.addView(this.c, euh.e(-1, -2, 80));
        this.U = new fo0(0, new sw9((Object) this, (byte) 22), i63.f, 350L, false);
        u0();
        v0();
        yyb yybVar = dxbVar.available_reactions;
        boolean z2 = yybVar instanceof zyb;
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
                df9.a((lsb) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
                spannableStringBuilder3 = spannableStringBuilder4;
                i6++;
                if (i6 >= i5) {
                    break;
                }
                spannableStringBuilder4 = spannableStringBuilder3;
            }
            this.h.append(spannableStringBuilder3);
            q0(0, this.a, false);
            z = true;
        } else {
            if (!(yybVar instanceof bzb)) {
                boolean z3 = yybVar instanceof azb;
                if (z3 && dxbVar.paid_media_allowed && dxbVar.paid_reactions_available) {
                    i2 = 2;
                    q0(2, this.a, false);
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
                            df9.a((lsb) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
                        q0(2, this.a, false);
                        this.e.f(fj6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                        this.h.K();
                        if (dxbVar.paid_media_allowed && dxbVar.paid_reactions_available) {
                            s0();
                        }
                        this.N.putAll(linkedHashMap);
                        this.P = this.a;
                        this.Q = this.c0;
                        this.fragmentView = p8aVar;
                        return p8aVar;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(fj6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                this.h.K();
                if (dxbVar.paid_media_allowed) {
                    s0();
                }
                this.N.putAll(linkedHashMap);
                this.P = this.a;
                this.Q = this.c0;
                this.fragmentView = p8aVar;
                return p8aVar;
            }
            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
            ArrayList<TLRPC.Reaction> arrayList4 = ((bzb) yybVar).reactions;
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
                        ka2 ka2Var = this.b;
                        i3 = i11;
                        nn e = df9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                        arrayList3.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (ka2Var != null) {
                            ka2Var.w(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                    lsb lsbVar = (lsb) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                    if (lsbVar != null) {
                        df9.a(lsbVar, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
            q0(1, this.a, false);
            z = true;
        }
        i2 = 2;
        this.e.f(fj6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
        this.h.K();
        if (dxbVar.paid_media_allowed) {
        }
        this.N.putAll(linkedHashMap);
        this.P = this.a;
        this.Q = this.c0;
        this.fragmentView = p8aVar;
        return p8aVar;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            lr5 lr5Var = this.parentLayout;
            if (lr5Var == null || lr5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.I;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(View view, boolean z) {
        this.J.add(view);
        this.K.add(Boolean.valueOf(z));
    }

    public final void k0(nn nnVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(nnVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            nn[] nnVarArr = (nn[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), nn.class);
            for (nn nnVar2 : nnVarArr) {
                nnVar2.setAnimateChanges();
            }
        }
    }

    public final boolean l0(boolean z) {
        final byte b = 1;
        boolean z2 = !this.L.keySet().equals(this.N.keySet());
        ujd ujdVar = this.a0;
        final byte b2 = 0;
        if (ujdVar != null && ujdVar.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = fj6.M0(2131743250, "UnsavedChanges");
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131745938, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(fj6.M0(2131754169, "ApplyTheme"), new re(this) { // from class: da2
                public final /* synthetic */ ma2 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b3 = b;
                    ma2 ma2Var = this.b;
                    switch (b3) {
                        case 0:
                            ma2Var.finishFragment();
                            break;
                        default:
                            ma2Var.s.performClick();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(fj6.M0(2131751329, null), new re(this) { // from class: da2
                public final /* synthetic */ ma2 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b3 = b2;
                    ma2 ma2Var = this.b;
                    switch (b3) {
                        case 0:
                            ma2Var.finishFragment();
                            break;
                        default:
                            ma2Var.s.performClick();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    public final void m0(boolean z) {
        if (this.a0 == null) {
            return;
        }
        if (this.c0 == 0) {
            this.c0 = 1;
        }
        int size = p0(true).size();
        this.b0 = size;
        if (this.a0.level >= size) {
            this.s.g(null, true);
            return;
        }
        if (z) {
            v41.b0(this).Q(R.raw.chats_infotip, 36, nm.X2(fj6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
        }
        this.s.setLvlRequiredState(this.b0);
    }

    public final void n0() {
        if (this.S) {
            this.S = false;
            if (!Build.MODEL.toLowerCase().startsWith("zte") || Build.VERSION.SDK_INT > 28) {
                this.h.clearFocus();
            } else {
                this.I.setFocusableInTouchMode(true);
                this.I.requestFocus();
            }
            ex7.e().k(ex7.l1, 512);
            this.c.setLayerType(2, null);
            this.U.a(false, true);
        }
    }

    public final boolean o0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        nn[] nnVarArr = (nn[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, nn.class);
        for (nn nnVar : nnVarArr) {
            this.L.remove(Long.valueOf(nnVar.documentId));
            this.M.remove(Long.valueOf(nnVar.documentId));
            this.b.z(Long.valueOf(nnVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        m0(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.S) {
            if (z) {
                n0();
                return false;
            }
        } else if (!l0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        mk7 messagesController = getMessagesController();
        long j = this.W;
        bxb O0 = messagesController.O0(Long.valueOf(j));
        this.Z = O0;
        byte b = 0;
        if (O0 == null) {
            bxb S = cn7.c0(this.currentAccount).S(j);
            this.Z = S;
            if (S != null) {
                getMessagesController().f4(this.Z, true);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().I0().a(-j, new fa2(this, b));
            getNotificationCenter().b(this, ex7.e5);
            this.O.addAll(getMediaDataController().n);
            ex7.e().k(ex7.l1, 512);
            getNotificationCenter().b(this, ex7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nm.r(this.e0);
        if (this.c0 == 2 && (this.Y != this.X || (this.Q != 2 && !this.P && !this.a))) {
            getMessagesController().Y4(this.W, this.c0, p0(false), this.Y, null, null, null);
        }
        getNotificationCenter().n(this, ex7.e5);
        getNotificationCenter().n(this, ex7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        t0();
        u0();
        v0();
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
                nm.i3(new ea2(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            tie tieVar = this.e;
            if (tieVar == null || !(tieVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            tie tieVar2 = this.e;
            tieVar2.setBackgroundColor(yle.v0(null, tieVar2.e.h ? yle.Z5 : yle.Y5, false));
        } catch (Exception e) {
            ug4.g(e, true);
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
                ka2 ka2Var = new ka2(this, this, getParentActivity(), getResourceProvider(), yle.u0(yle.A6, getResourceProvider()));
                this.b = ka2Var;
                ka2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                ane.h(yle.X5, null, this.b);
                this.c.addView(this.b, euh.e(-1, -2, 80));
                if0 if0Var = new if0(getParentActivity(), getResourceProvider());
                this.d = if0Var;
                if0Var.setOnBackspace(new fa2(this, b));
                this.c.addView(this.d, euh.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.M;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.w((Long) obj, false);
                }
            }
            nm.i3(new sd((byte) 22), 200L);
        }
    }

    public final ArrayList p0(boolean z) {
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
                    lsb lsbVar = (lsb) obj2;
                    if (l.longValue() == lsbVar.activate_animation.id) {
                        TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                        tL_reactionEmoji.emoticon = lsbVar.reaction;
                        arrayList.add(tL_reactionEmoji);
                        break;
                    }
                }
            }
        }
        return z ? arrayList2 : arrayList;
    }

    public final void q0(int i, boolean z, boolean z2) {
        if (this.c0 == i && this.a == z) {
            return;
        }
        this.a = z;
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int v0 = yle.v0(null, z3 ? yle.Z5 : yle.Y5, false);
        tie tieVar = this.e;
        if (!z2) {
            ane.h(z3 ? yle.Z5 : yle.Y5, null, tieVar);
        } else if (z3) {
            tieVar.b(v0, true);
        } else {
            tieVar.setBackgroundColorAnimatedReverse(v0);
        }
        this.c0 = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(false);
                return;
            } else {
                n0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(i63.f).setListener(new sz0(this, (byte) 24)).start();
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.I.j3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(i63.f).start();
            this.I.post(new ea2(this, (byte) 2));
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
                    df9.a((lsb) arrayList.get(i3), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.R) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                qaa qaaVar = this.b.t0;
                if (qaaVar != null) {
                    qaaVar.f();
                }
                m0(false);
            }
        }
    }

    public final void r0(float f) {
        float a = mvh.a(f, 0.0f, 1.0f);
        ie ieVar = this.c;
        if (ieVar != null && this.w != null) {
            ieVar.setTranslationY((1.0f - a) * ieVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        t0();
        v0();
    }

    public final void s0() {
        tie tieVar = this.r;
        boolean z = tieVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            tieVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            nn nnVar = (nn) linkedHashMap.remove(-1L);
            if (nnVar != null) {
                nnVar.setRemoved(new bz1(this, nnVar, (byte) 22));
            }
            k0(nnVar);
            this.b.w(-1L, true);
            m0(false);
            this.h.setMaxLength(i);
            q0(this.c0, this.a, true);
        } else {
            tieVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                la2 la2Var = new la2(this);
                la2Var.cacheType = cn.f();
                la2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, la2Var);
                spannableString.setSpan(la2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                m0(true);
                k0(la2Var);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            q0(this.c0, true, true);
        }
        this.h.k(true);
    }

    public final void t0() {
        if (this.w == null || this.s == null) {
            return;
        }
        fo0 fo0Var = this.U;
        int round = Math.round((1.0f - (fo0Var != null ? fo0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = nm.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = nm.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void u0() {
        if (this.c != null) {
            this.H.setColor(yle.u0(yle.X5, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (this.I == null) {
            return;
        }
        fo0 fo0Var = this.U;
        int Y1 = nm.Y1(fo0Var != null ? fo0Var.e : 0.0f, nm.M(72.0f), nm.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        l8f l8fVar = this.I;
        ex5 ex5Var = this.mSystemInsets;
        di0.i(l8fVar, ex5Var.b, ex5Var.d, a.getCurrentActionBarHeight(), Y1);
    }
}
