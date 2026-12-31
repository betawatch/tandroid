// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nn6 extends FrameLayout implements tue {
    public TLRPC.FileLocation H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public final byte N;
    public int O;
    public mn6 P;
    public final int Q;
    public final f9b R;
    public boolean S;
    public final ku5 a;
    public final kpa b;
    public final kpa c;
    public final wue d;
    public final nd0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public e0d r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public nn6(int i, int i2, wue wueVar, Context context, boolean z) {
        super(context);
        this.O = -1;
        this.Q = zhf.w0;
        byte b = 0;
        this.R = new f9b(null, false);
        this.d = wueVar;
        this.L = ave.u0(ave.s6, wueVar);
        this.M = ave.u0(ave.h6, wueVar);
        this.N = i2;
        this.e = new nd0((wue) null);
        ku5 ku5Var = new ku5(this, context, wueVar, (byte) 1);
        this.a = ku5Var;
        ku5Var.setRoundRadius(pm.M(23.0f));
        boolean z2 = rf6.a0;
        addView(ku5Var, g2i.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.b = kpaVar;
        bwe.W(kpaVar, ave.A6, wueVar);
        kpaVar.setTextSize(17);
        kpaVar.setTypeface(pm.o());
        kpaVar.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z3 = rf6.a0;
        addView(kpaVar, g2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        ws7.i(kpaVar);
        kpa kpaVar2 = new kpa(context);
        this.c = kpaVar2;
        kpaVar2.setTextSize(14);
        kpaVar2.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z4 = rf6.a0;
        addView(kpaVar2, g2i.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = ave.Ei;
            rq9 d0 = ave.d0(ave.u0(i3, wueVar), 1, -1);
            xve M = bwe.M(i3);
            imageView.setBackground(d0);
            bwe.j(imageView, d0, null, M, wueVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            bwe.s(imageView, ave.Di, wueVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, g2i.e(60, 64, (rf6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new ln6(this, b));
            imageView.setContentDescription(rf6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.S) {
            return;
        }
        int i = ave.s6;
        wue wueVar = this.d;
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(ave.h6, wueVar);
        if (u0 == this.L && u02 == this.M) {
            return;
        }
        kpa kpaVar = this.c;
        if (kpaVar != null) {
            int textColor = kpaVar.getTextColor();
            if (textColor == this.L) {
                kpaVar.setTextColor(u0);
            } else if (textColor == this.M) {
                kpaVar.setTextColor(u02);
            }
        }
        this.L = u0;
        this.M = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        kpa kpaVar = this.c;
        kpa kpaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            kpaVar2.l("", false);
            kpaVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        byte b = this.N;
        if (imageView != null) {
            boolean b2 = this.P.b(this, false);
            imageView.setVisibility(b2 ? 0 : 4);
            boolean z2 = rf6.a0;
            kpaVar2.setLayoutParams(g2i.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? b2 ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, rf6.a0 ? b + 68 : b2 ? 46 : 28, 0.0f));
            boolean z3 = rf6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? b2 ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = b2 ? 46 : 28;
            }
            kpaVar.setLayoutParams(g2i.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = rf6.a0;
                kpaVar2.setLayoutParams(g2i.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, rf6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = rf6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                kpaVar.setLayoutParams(g2i.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
            }
        }
        this.J = z;
        setWillNotDraw(true ^ z);
        d(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x018f, code lost:
    
        if (r15.equals(r10) != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0069, code lost:
    
        if (r15.equals(r14.x) != false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i) {
        String str;
        TLRPC.FileLocation fileLocation;
        String str2;
        t9d t9dVar;
        TLRPC.FileLocation fileLocation2;
        TLObject tLObject = this.n;
        if (tLObject != null) {
            boolean z = tLObject instanceof s8d;
            ku5 ku5Var = this.a;
            kpa kpaVar = this.b;
            nd0 nd0Var = this.e;
            boolean z2 = true;
            kpa kpaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof iqb) {
                    iqb iqbVar = (iqb) tLObject;
                    wsb wsbVar = iqbVar.photo;
                    TLRPC.FileLocation fileLocation3 = wsbVar != null ? wsbVar.photo_small : null;
                    if (i != 0) {
                        int i2 = gg7.A5;
                        boolean z3 = (i & 2) != 0 && ((fileLocation = this.H) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation.volume_id == fileLocation3.volume_id && fileLocation.local_id == fileLocation3.local_id));
                        if (z3 || this.s != null || (r10 = this.x) == null || (i & 1) == 0) {
                            str = null;
                        } else {
                            str = iqbVar.title;
                        }
                        z2 = z3;
                        if (!z2) {
                            return;
                        }
                    } else {
                        str = null;
                    }
                    nd0Var.o(iqbVar);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        kpaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = iqbVar.title;
                        }
                        this.x = str;
                        kpaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.L;
                    if (charSequence2 != null) {
                        kpaVar2.setTextColor(i3);
                        kpaVar2.l(this.w, false);
                    } else {
                        kpaVar2.setTextColor(i3);
                        if (iqbVar.participants_count != 0) {
                            if (!gd2.T(iqbVar) || iqbVar.megagroup) {
                                kpaVar2.l(rf6.G(iqbVar.participants_count, "Members", new Object[0]), false);
                            } else {
                                kpaVar2.l(rf6.G(iqbVar.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (iqbVar.has_geo) {
                            kpaVar2.l(rf6.M0(2131748248, null), false);
                        } else if (gd2.t0(iqbVar)) {
                            kpaVar2.l(rf6.M0(2131748244, null), false);
                        } else {
                            kpaVar2.l(rf6.M0(2131748247, null), false);
                        }
                    }
                    this.H = fileLocation3;
                    ku5Var.g(iqbVar, nd0Var);
                    return;
                }
                return;
            }
            s8d s8dVar = (s8d) tLObject;
            q9d q9dVar = s8dVar.photo;
            TLRPC.FileLocation fileLocation4 = q9dVar != null ? q9dVar.photo_small : null;
            if (i != 0) {
                int i4 = gg7.A5;
                boolean z4 = (i & 2) != 0 && ((fileLocation2 = this.H) == null ? fileLocation4 != null : !(fileLocation4 != null && fileLocation2.volume_id == fileLocation4.volume_id && fileLocation2.local_id == fileLocation4.local_id));
                if (!z4 && (i & 4) != 0) {
                    t9d t9dVar2 = s8dVar.status;
                    if ((t9dVar2 != null ? t9dVar2.expires : 0) != this.y) {
                        z4 = true;
                    }
                }
                if (z4 || this.s != null || this.x == null || (i & 1) == 0) {
                    str2 = null;
                } else {
                    str2 = iif.r(s8dVar);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            nd0Var.p(s8dVar);
            t9d t9dVar3 = s8dVar.status;
            if (t9dVar3 != null) {
                this.y = t9dVar3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                kpaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = iif.r(s8dVar);
                }
                this.x = str2;
                kpaVar.l(c50.f(kpaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                kpaVar2.setTextColor(this.L);
                kpaVar2.l(this.w, false);
            } else {
                String q = nth.q(s8dVar);
                if (s8dVar.bot) {
                    kpaVar2.setTextColor(this.L);
                    if (this.K && !TextUtils.isEmpty(q)) {
                        kpaVar2.l(q, false);
                    } else if (s8dVar.bot_chat_history || this.I) {
                        kpaVar2.l(rf6.M0(2131752889, null), false);
                    } else {
                        kpaVar2.l(rf6.M0(2131752890, null), false);
                    }
                } else if (!this.K || TextUtils.isEmpty(q)) {
                    long j = s8dVar.id;
                    int i5 = this.Q;
                    if (j == zhf.h(i5).e() || (((t9dVar = s8dVar.status) != null && t9dVar.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || gg7.w1(i5).f0.containsKey(Long.valueOf(s8dVar.id)))) {
                        kpaVar2.setTextColor(this.M);
                        kpaVar2.l(rf6.M0(2131747358, null), false);
                    } else {
                        kpaVar2.setTextColor(this.L);
                        kpaVar2.l(rf6.d0(i5, s8dVar, null, null), false);
                    }
                } else {
                    kpaVar2.l(q, false);
                    kpaVar2.setTextColor(this.L);
                }
            }
            this.H = fileLocation4;
            ku5Var.g(s8dVar, nd0Var);
        }
    }

    public wf0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public f9b getStoryAvatarParams() {
        return this.R;
    }

    public e0d getStoryItem() {
        return this.r;
    }

    public long getUserId() {
        TLObject tLObject = this.n;
        if (tLObject instanceof s8d) {
            return ((s8d) tLObject).id;
        }
        return 0L;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.J) {
            int i = this.O;
            if (i >= 0) {
                ave.i0.setColor(ave.u0(i, this.d));
            }
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(68.0f) : 0), getMeasuredHeight() - 1, this.O >= 0 ? ave.i0 : ave.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.J ? 1 : 0), TLObject.FLAG_30));
    }

    public void setCustomImageVisible(boolean z) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(z ? 0 : 8);
    }

    public void setCustomRightImage(int i) {
        ImageView imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setImageResource(i);
        this.h.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(this.h, ave.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, g2i.e(52, 64, (rf6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(mn6 mn6Var) {
        this.P = mn6Var;
    }

    public void setDividerColor(int i) {
        this.O = i;
    }

    public void setIsAdmin(boolean z) {
        this.I = z;
    }

    public void setNameColor(int i) {
        kpa kpaVar = this.b;
        bwe.q(kpaVar);
        kpaVar.setTextColor(i);
    }

    @Override // tue
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
