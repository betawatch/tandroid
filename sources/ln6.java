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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ln6 extends FrameLayout implements ptb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public kn6 M;
    public final int N;
    public final kcb O;
    public boolean P;
    public final jn6 a;
    public final ura b;
    public final ura c;
    public final stb d;
    public final oc0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public ln6(Context context, int i, int i2, boolean z, stb stbVar) {
        super(context);
        this.L = -1;
        this.N = ygc.t0;
        this.O = new kcb(null, false);
        this.d = stbVar;
        this.I = xtb.v0(xtb.y6, stbVar);
        this.J = xtb.v0(xtb.n6, stbVar);
        this.K = i2;
        this.e = new oc0((stb) null);
        jn6 jn6Var = new jn6(this, context, stbVar);
        this.a = jn6Var;
        jn6Var.setRoundRadius(ol.M(23.0f));
        boolean z2 = pf6.a0;
        addView(jn6Var, tye.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        ura uraVar = new ura(context);
        this.b = uraVar;
        vub.W(uraVar, xtb.G6, stbVar);
        uraVar.setTextSize(17);
        uraVar.setTypeface(ol.o());
        uraVar.setGravity((pf6.a0 ? 5 : 3) | 48);
        boolean z3 = pf6.a0;
        addView(uraVar, tye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        es7.i(uraVar);
        ura uraVar2 = new ura(context);
        this.c = uraVar2;
        uraVar2.setTextSize(14);
        uraVar2.setGravity((pf6.a0 ? 5 : 3) | 48);
        boolean z4 = pf6.a0;
        addView(uraVar2, tye.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = xtb.Mi;
            eg0 f0 = xtb.f0(xtb.v0(i3, stbVar), 1, -1);
            rub M = vub.M(i3);
            imageView.setBackground(f0);
            vub.j(imageView, f0, null, M, stbVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            vub.s(imageView, xtb.Li, stbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, tye.e(60, 64, (pf6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new ne5(this, (byte) 24));
            imageView.setContentDescription(pf6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = xtb.y6;
        stb stbVar = this.d;
        int v0 = xtb.v0(i, stbVar);
        int v02 = xtb.v0(xtb.n6, stbVar);
        if (v0 == this.I && v02 == this.J) {
            return;
        }
        ura uraVar = this.c;
        if (uraVar != null) {
            int textColor = uraVar.getTextColor();
            if (textColor == this.I) {
                uraVar.setTextColor(v0);
            } else if (textColor == this.J) {
                uraVar.setTextColor(v02);
            }
        }
        this.I = v0;
        this.J = v02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        ura uraVar = this.c;
        ura uraVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            uraVar2.l("", false);
            uraVar.l("", false);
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
            boolean z2 = pf6.a0;
            uraVar2.setLayoutParams(tye.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? a ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, pf6.a0 ? b + 68 : a ? 46 : 28, 0.0f));
            boolean z3 = pf6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? a ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = a ? 46 : 28;
            }
            uraVar.setLayoutParams(tye.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = pf6.a0;
                uraVar2.setLayoutParams(tye.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, pf6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = pf6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                uraVar.setLayoutParams(tye.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            jn6 jn6Var = this.a;
            ura uraVar = this.b;
            oc0 oc0Var = this.e;
            boolean z2 = true;
            ura uraVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = zg7.s5;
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
                    oc0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        uraVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        uraVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        uraVar2.setTextColor(i3);
                        uraVar2.l(this.w, false);
                    } else {
                        uraVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!ne2.T(chat) || chat.megagroup) {
                                uraVar2.l(pf6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                uraVar2.l(pf6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            uraVar2.l(pf6.M0(2131748385, null), false);
                        } else if (ne2.t0(chat)) {
                            uraVar2.l(pf6.M0(2131748381, null), false);
                        } else {
                            uraVar2.l(pf6.M0(2131748384, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    jn6Var.g(chat, oc0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = zg7.s5;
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
                    str2 = mhc.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            oc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                uraVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = mhc.r(user);
                }
                this.x = str2;
                uraVar.l(z00.f(uraVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                uraVar2.setTextColor(this.I);
                uraVar2.l(this.w, false);
            } else {
                String q = uh3.q(user);
                if (user.bot) {
                    uraVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        uraVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        uraVar2.l(pf6.M0(2131752919, null), false);
                    } else {
                        uraVar2.l(pf6.M0(2131752920, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == ygc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || zg7.s1(i5).a0.containsKey(Long.valueOf(user.id)))) {
                        uraVar2.setTextColor(this.J);
                        uraVar2.l(pf6.M0(2131747540, null), false);
                    } else {
                        uraVar2.setTextColor(this.I);
                        uraVar2.l(pf6.d0(i5, user, null, null), false);
                    }
                } else {
                    uraVar2.l(q, false);
                    uraVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            jn6Var.g(user, oc0Var);
        }
    }

    public af0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public kcb getStoryAvatarParams() {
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
                xtb.k0.setColor(xtb.v0(i, this.d));
            }
            canvas.drawLine(pf6.a0 ? 0.0f : ol.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? xtb.k0 : xtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(64.0f) + (this.G ? 1 : 0), TLObject.FLAG_30));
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
        vub.s(this.h, xtb.dh, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, tye.e(52, 64, (pf6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(kn6 kn6Var) {
        this.M = kn6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        ura uraVar = this.b;
        vub.q(uraVar);
        uraVar.setTextColor(i);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
