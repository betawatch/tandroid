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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sm6 extends FrameLayout implements vsb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public rm6 M;
    public final int N;
    public final qbb O;
    public boolean P;
    public final qm6 a;
    public final dra b;
    public final dra c;
    public final ysb d;
    public final bc0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public sm6(Context context, int i, int i2, boolean z, ysb ysbVar) {
        super(context);
        this.L = -1;
        this.N = bgc.t0;
        this.O = new qbb(null, false);
        this.d = ysbVar;
        this.I = ctb.v0(ctb.y6, ysbVar);
        this.J = ctb.v0(ctb.n6, ysbVar);
        this.K = i2;
        this.e = new bc0((ysb) null);
        qm6 qm6Var = new qm6(this, context, ysbVar);
        this.a = qm6Var;
        qm6Var.setRoundRadius(gl.M(23.0f));
        boolean z2 = ve6.a0;
        addView(qm6Var, uxe.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        dra draVar = new dra(context);
        this.b = draVar;
        aub.W(draVar, ctb.G6, ysbVar);
        draVar.setTextSize(17);
        draVar.setTypeface(gl.o());
        draVar.setGravity((ve6.a0 ? 5 : 3) | 48);
        boolean z3 = ve6.a0;
        addView(draVar, uxe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        nr7.i(draVar);
        dra draVar2 = new dra(context);
        this.c = draVar2;
        draVar2.setTextSize(14);
        draVar2.setGravity((ve6.a0 ? 5 : 3) | 48);
        boolean z4 = ve6.a0;
        addView(draVar2, uxe.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = ctb.Mi;
            rf0 f0 = ctb.f0(ctb.v0(i3, ysbVar), 1, -1);
            wtb M = aub.M(i3);
            imageView.setBackground(f0);
            aub.j(imageView, f0, null, M, ysbVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            aub.s(imageView, ctb.Li, ysbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, uxe.e(60, 64, (ve6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new td5(this, (byte) 24));
            imageView.setContentDescription(ve6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = ctb.y6;
        ysb ysbVar = this.d;
        int v0 = ctb.v0(i, ysbVar);
        int v02 = ctb.v0(ctb.n6, ysbVar);
        if (v0 == this.I && v02 == this.J) {
            return;
        }
        dra draVar = this.c;
        if (draVar != null) {
            int textColor = draVar.getTextColor();
            if (textColor == this.I) {
                draVar.setTextColor(v0);
            } else if (textColor == this.J) {
                draVar.setTextColor(v02);
            }
        }
        this.I = v0;
        this.J = v02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        dra draVar = this.c;
        dra draVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            draVar2.l("", false);
            draVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        byte b = this.K;
        if (imageView != null) {
            boolean a = this.M.a(this, false);
            imageView.setVisibility(a ? 0 : 4);
            boolean z2 = ve6.a0;
            draVar2.setLayoutParams(uxe.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? a ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ve6.a0 ? b + 68 : a ? 46 : 28, 0.0f));
            boolean z3 = ve6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? a ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = a ? 46 : 28;
            }
            draVar.setLayoutParams(uxe.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = ve6.a0;
                draVar2.setLayoutParams(uxe.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ve6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = ve6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                draVar.setLayoutParams(uxe.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
            }
        }
        this.G = z;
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
        TLRPC.UserStatus userStatus;
        TLRPC.FileLocation fileLocation2;
        TLObject tLObject = this.n;
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.User;
            qm6 qm6Var = this.a;
            dra draVar = this.b;
            bc0 bc0Var = this.e;
            boolean z2 = true;
            dra draVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = fg7.s5;
                        boolean z3 = (i & 2) != 0 && ((fileLocation = this.E) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation.volume_id == fileLocation3.volume_id && fileLocation.local_id == fileLocation3.local_id));
                        if (z3 || this.s != null || (r10 = this.x) == null || (i & 1) == 0) {
                            str = null;
                        } else {
                            str = chat.title;
                        }
                        z2 = z3;
                        if (!z2) {
                            return;
                        }
                    } else {
                        str = null;
                    }
                    bc0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        draVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        draVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        draVar2.setTextColor(i3);
                        draVar2.l(this.w, false);
                    } else {
                        draVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!ae2.T(chat) || chat.megagroup) {
                                draVar2.l(ve6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                draVar2.l(ve6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            draVar2.l(ve6.M0(2131748388, null), false);
                        } else if (ae2.t0(chat)) {
                            draVar2.l(ve6.M0(2131748384, null), false);
                        } else {
                            draVar2.l(ve6.M0(2131748387, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    qm6Var.g(chat, bc0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = fg7.s5;
                boolean z4 = (i & 2) != 0 && ((fileLocation2 = this.E) == null ? fileLocation4 != null : !(fileLocation4 != null && fileLocation2.volume_id == fileLocation4.volume_id && fileLocation2.local_id == fileLocation4.local_id));
                if (!z4 && (i & 4) != 0) {
                    TLRPC.UserStatus userStatus2 = user.status;
                    if ((userStatus2 != null ? userStatus2.expires : 0) != this.y) {
                        z4 = true;
                    }
                }
                if (z4 || this.s != null || this.x == null || (i & 1) == 0) {
                    str2 = null;
                } else {
                    str2 = ogc.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            bc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                draVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = ogc.r(user);
                }
                this.x = str2;
                draVar.l(m00.f(draVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                draVar2.setTextColor(this.I);
                draVar2.l(this.w, false);
            } else {
                String q = bh3.q(user);
                if (user.bot) {
                    draVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        draVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        draVar2.l(ve6.M0(2131752919, null), false);
                    } else {
                        draVar2.l(ve6.M0(2131752920, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == bgc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || fg7.s1(i5).a0.containsKey(Long.valueOf(user.id)))) {
                        draVar2.setTextColor(this.J);
                        draVar2.l(ve6.M0(2131747545, null), false);
                    } else {
                        draVar2.setTextColor(this.I);
                        draVar2.l(ve6.d0(i5, user, null, null), false);
                    }
                } else {
                    draVar2.l(q, false);
                    draVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            qm6Var.g(user, bc0Var);
        }
    }

    public ne0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public qbb getStoryAvatarParams() {
        return this.O;
    }

    public TL_stories.StoryItem getStoryItem() {
        return this.r;
    }

    public long getUserId() {
        TLObject tLObject = this.n;
        if (tLObject instanceof TLRPC.User) {
            return ((TLRPC.User) tLObject).id;
        }
        return 0L;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.G) {
            int i = this.L;
            if (i >= 0) {
                ctb.k0.setColor(ctb.v0(i, this.d));
            }
            canvas.drawLine(ve6.a0 ? 0.0f : gl.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? ctb.k0 : ctb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(64.0f) + (this.G ? 1 : 0), TLObject.FLAG_30));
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
        aub.s(this.h, ctb.dh, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, uxe.e(52, 64, (ve6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(rm6 rm6Var) {
        this.M = rm6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        dra draVar = this.b;
        aub.q(draVar);
        draVar.setTextColor(i);
    }

    @Override // vsb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
