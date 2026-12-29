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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fr6 extends FrameLayout implements rle {
    public TLRPC.FileLocation H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public final byte N;
    public int O;
    public er6 P;
    public final int Q;
    public final jgb R;
    public boolean S;
    public final dr6 a;
    public final bwa b;
    public final bwa c;
    public final ule d;
    public final sd0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public fr6(int i, int i2, ule uleVar, Context context, boolean z) {
        super(context);
        this.O = -1;
        this.Q = t9f.w0;
        byte b = 0;
        this.R = new jgb(null, false);
        this.d = uleVar;
        this.L = yle.u0(yle.s6, uleVar);
        this.M = yle.u0(yle.h6, uleVar);
        this.N = i2;
        this.e = new sd0((ule) null);
        dr6 dr6Var = new dr6(this, context, uleVar);
        this.a = dr6Var;
        dr6Var.setRoundRadius(nm.M(23.0f));
        boolean z2 = fj6.a0;
        addView(dr6Var, euh.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.b = bwaVar;
        ane.W(bwaVar, yle.A6, uleVar);
        bwaVar.setTextSize(17);
        bwaVar.setTypeface(nm.o());
        bwaVar.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z3 = fj6.a0;
        addView(bwaVar, euh.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        ex7.i(bwaVar);
        bwa bwaVar2 = new bwa(context);
        this.c = bwaVar2;
        bwaVar2.setTextSize(14);
        bwaVar2.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z4 = fj6.a0;
        addView(bwaVar2, euh.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = yle.Ei;
            qw9 d0 = yle.d0(yle.u0(i3, uleVar), 1, -1);
            wme M = ane.M(i3);
            imageView.setBackground(d0);
            ane.j(imageView, d0, null, M, uleVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            ane.s(imageView, yle.Di, uleVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, euh.e(60, 64, (fj6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new cr6(this, b));
            imageView.setContentDescription(fj6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.S) {
            return;
        }
        int i = yle.s6;
        ule uleVar = this.d;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(yle.h6, uleVar);
        if (u0 == this.L && u02 == this.M) {
            return;
        }
        bwa bwaVar = this.c;
        if (bwaVar != null) {
            int textColor = bwaVar.getTextColor();
            if (textColor == this.L) {
                bwaVar.setTextColor(u0);
            } else if (textColor == this.M) {
                bwaVar.setTextColor(u02);
            }
        }
        this.L = u0;
        this.M = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        bwa bwaVar = this.c;
        bwa bwaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            bwaVar2.l("", false);
            bwaVar.l("", false);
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
            boolean z2 = fj6.a0;
            bwaVar2.setLayoutParams(euh.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? b2 ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, fj6.a0 ? b + 68 : b2 ? 46 : 28, 0.0f));
            boolean z3 = fj6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? b2 ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = b2 ? 46 : 28;
            }
            bwaVar.setLayoutParams(euh.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = fj6.a0;
                bwaVar2.setLayoutParams(euh.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, fj6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = fj6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                bwaVar.setLayoutParams(euh.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
        h3d h3dVar;
        TLRPC.FileLocation fileLocation2;
        TLObject tLObject = this.n;
        if (tLObject != null) {
            boolean z = tLObject instanceof k2d;
            dr6 dr6Var = this.a;
            bwa bwaVar = this.b;
            sd0 sd0Var = this.e;
            boolean z2 = true;
            bwa bwaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof bxb) {
                    bxb bxbVar = (bxb) tLObject;
                    TLRPC.ChatPhoto chatPhoto = bxbVar.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = mk7.A5;
                        boolean z3 = (i & 2) != 0 && ((fileLocation = this.H) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation.volume_id == fileLocation3.volume_id && fileLocation.local_id == fileLocation3.local_id));
                        if (z3 || this.s != null || (r10 = this.x) == null || (i & 1) == 0) {
                            str = null;
                        } else {
                            str = bxbVar.title;
                        }
                        z2 = z3;
                        if (!z2) {
                            return;
                        }
                    } else {
                        str = null;
                    }
                    sd0Var.o(bxbVar);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        bwaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = bxbVar.title;
                        }
                        this.x = str;
                        bwaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.L;
                    if (charSequence2 != null) {
                        bwaVar2.setTextColor(i3);
                        bwaVar2.l(this.w, false);
                    } else {
                        bwaVar2.setTextColor(i3);
                        if (bxbVar.participants_count != 0) {
                            if (!qe2.T(bxbVar) || bxbVar.megagroup) {
                                bwaVar2.l(fj6.G(bxbVar.participants_count, "Members", new Object[0]), false);
                            } else {
                                bwaVar2.l(fj6.G(bxbVar.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (bxbVar.has_geo) {
                            bwaVar2.l(fj6.M0(2131748248, null), false);
                        } else if (qe2.t0(bxbVar)) {
                            bwaVar2.l(fj6.M0(2131748244, null), false);
                        } else {
                            bwaVar2.l(fj6.M0(2131748247, null), false);
                        }
                    }
                    this.H = fileLocation3;
                    dr6Var.g(bxbVar, sd0Var);
                    return;
                }
                return;
            }
            k2d k2dVar = (k2d) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = mk7.A5;
                boolean z4 = (i & 2) != 0 && ((fileLocation2 = this.H) == null ? fileLocation4 != null : !(fileLocation4 != null && fileLocation2.volume_id == fileLocation4.volume_id && fileLocation2.local_id == fileLocation4.local_id));
                if (!z4 && (i & 4) != 0) {
                    h3d h3dVar2 = k2dVar.status;
                    if ((h3dVar2 != null ? h3dVar2.expires : 0) != this.y) {
                        z4 = true;
                    }
                }
                if (z4 || this.s != null || this.x == null || (i & 1) == 0) {
                    str2 = null;
                } else {
                    str2 = faf.r(k2dVar);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            sd0Var.p(k2dVar);
            h3d h3dVar3 = k2dVar.status;
            if (h3dVar3 != null) {
                this.y = h3dVar3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                bwaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = faf.r(k2dVar);
                }
                this.x = str2;
                bwaVar.l(h50.f(bwaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                bwaVar2.setTextColor(this.L);
                bwaVar2.l(this.w, false);
            } else {
                String q = gj3.q(k2dVar);
                if (k2dVar.bot) {
                    bwaVar2.setTextColor(this.L);
                    if (this.K && !TextUtils.isEmpty(q)) {
                        bwaVar2.l(q, false);
                    } else if (k2dVar.bot_chat_history || this.I) {
                        bwaVar2.l(fj6.M0(2131752889, null), false);
                    } else {
                        bwaVar2.l(fj6.M0(2131752890, null), false);
                    }
                } else if (!this.K || TextUtils.isEmpty(q)) {
                    long j = k2dVar.id;
                    int i5 = this.Q;
                    if (j == t9f.h(i5).e() || (((h3dVar = k2dVar.status) != null && h3dVar.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || mk7.w1(i5).f0.containsKey(Long.valueOf(k2dVar.id)))) {
                        bwaVar2.setTextColor(this.M);
                        bwaVar2.l(fj6.M0(2131747358, null), false);
                    } else {
                        bwaVar2.setTextColor(this.L);
                        bwaVar2.l(fj6.d0(i5, k2dVar, null, null), false);
                    }
                } else {
                    bwaVar2.l(q, false);
                    bwaVar2.setTextColor(this.L);
                }
            }
            this.H = fileLocation4;
            dr6Var.g(k2dVar, sd0Var);
        }
    }

    public cg0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public jgb getStoryAvatarParams() {
        return this.R;
    }

    public TL_stories.StoryItem getStoryItem() {
        return this.r;
    }

    public long getUserId() {
        TLObject tLObject = this.n;
        if (tLObject instanceof k2d) {
            return ((k2d) tLObject).id;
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
                yle.i0.setColor(yle.u0(i, this.d));
            }
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(68.0f) : 0), getMeasuredHeight() - 1, this.O >= 0 ? yle.i0 : yle.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.J ? 1 : 0), TLObject.FLAG_30));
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
        ane.s(this.h, yle.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, euh.e(52, 64, (fj6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(er6 er6Var) {
        this.P = er6Var;
    }

    public void setDividerColor(int i) {
        this.O = i;
    }

    public void setIsAdmin(boolean z) {
        this.I = z;
    }

    public void setNameColor(int i) {
        bwa bwaVar = this.b;
        ane.q(bwaVar);
        bwaVar.setTextColor(i);
    }

    @Override // rle
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
