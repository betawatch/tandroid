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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kn6 extends FrameLayout implements otb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public jn6 M;
    public final int N;
    public final jcb O;
    public boolean P;
    public final in6 a;
    public final tra b;
    public final tra c;
    public final rtb d;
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
    public kn6(Context context, int i, int i2, boolean z, rtb rtbVar) {
        super(context);
        this.L = -1;
        this.N = xgc.t0;
        this.O = new jcb(null, false);
        this.d = rtbVar;
        this.I = wtb.v0(wtb.y6, rtbVar);
        this.J = wtb.v0(wtb.n6, rtbVar);
        this.K = i2;
        this.e = new oc0((rtb) null);
        in6 in6Var = new in6(this, context, rtbVar);
        this.a = in6Var;
        in6Var.setRoundRadius(ol.M(23.0f));
        boolean z2 = of6.a0;
        addView(in6Var, sye.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        tra traVar = new tra(context);
        this.b = traVar;
        uub.W(traVar, wtb.G6, rtbVar);
        traVar.setTextSize(17);
        traVar.setTypeface(ol.o());
        traVar.setGravity((of6.a0 ? 5 : 3) | 48);
        boolean z3 = of6.a0;
        addView(traVar, sye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        ds7.i(traVar);
        tra traVar2 = new tra(context);
        this.c = traVar2;
        traVar2.setTextSize(14);
        traVar2.setGravity((of6.a0 ? 5 : 3) | 48);
        boolean z4 = of6.a0;
        addView(traVar2, sye.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = wtb.Mi;
            eg0 f0 = wtb.f0(wtb.v0(i3, rtbVar), 1, -1);
            qub M = uub.M(i3);
            imageView.setBackground(f0);
            uub.j(imageView, f0, null, M, rtbVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            uub.s(imageView, wtb.Li, rtbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, sye.e(60, 64, (of6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new me5(this, (byte) 24));
            imageView.setContentDescription(of6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = wtb.y6;
        rtb rtbVar = this.d;
        int v0 = wtb.v0(i, rtbVar);
        int v02 = wtb.v0(wtb.n6, rtbVar);
        if (v0 == this.I && v02 == this.J) {
            return;
        }
        tra traVar = this.c;
        if (traVar != null) {
            int textColor = traVar.getTextColor();
            if (textColor == this.I) {
                traVar.setTextColor(v0);
            } else if (textColor == this.J) {
                traVar.setTextColor(v02);
            }
        }
        this.I = v0;
        this.J = v02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        tra traVar = this.c;
        tra traVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            traVar2.l("", false);
            traVar.l("", false);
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
            boolean z2 = of6.a0;
            traVar2.setLayoutParams(sye.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? a ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, of6.a0 ? b + 68 : a ? 46 : 28, 0.0f));
            boolean z3 = of6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? a ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = a ? 46 : 28;
            }
            traVar.setLayoutParams(sye.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = of6.a0;
                traVar2.setLayoutParams(sye.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, of6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = of6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                traVar.setLayoutParams(sye.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            in6 in6Var = this.a;
            tra traVar = this.b;
            oc0 oc0Var = this.e;
            boolean z2 = true;
            tra traVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = yg7.s5;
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
                        traVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        traVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        traVar2.setTextColor(i3);
                        traVar2.l(this.w, false);
                    } else {
                        traVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!ne2.T(chat) || chat.megagroup) {
                                traVar2.l(of6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                traVar2.l(of6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            traVar2.l(of6.M0(2131748385, null), false);
                        } else if (ne2.t0(chat)) {
                            traVar2.l(of6.M0(2131748381, null), false);
                        } else {
                            traVar2.l(of6.M0(2131748384, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    in6Var.g(chat, oc0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = yg7.s5;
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
                    str2 = lhc.r(user);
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
                traVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = lhc.r(user);
                }
                this.x = str2;
                traVar.l(z00.f(traVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                traVar2.setTextColor(this.I);
                traVar2.l(this.w, false);
            } else {
                String q = uh3.q(user);
                if (user.bot) {
                    traVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        traVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        traVar2.l(of6.M0(2131752919, null), false);
                    } else {
                        traVar2.l(of6.M0(2131752920, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == xgc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || yg7.s1(i5).a0.containsKey(Long.valueOf(user.id)))) {
                        traVar2.setTextColor(this.J);
                        traVar2.l(of6.M0(2131747540, null), false);
                    } else {
                        traVar2.setTextColor(this.I);
                        traVar2.l(of6.d0(i5, user, null, null), false);
                    }
                } else {
                    traVar2.l(q, false);
                    traVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            in6Var.g(user, oc0Var);
        }
    }

    public af0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public jcb getStoryAvatarParams() {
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
                wtb.k0.setColor(wtb.v0(i, this.d));
            }
            canvas.drawLine(of6.a0 ? 0.0f : ol.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? wtb.k0 : wtb.j0);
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
        uub.s(this.h, wtb.dh, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, sye.e(52, 64, (of6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(jn6 jn6Var) {
        this.M = jn6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        tra traVar = this.b;
        uub.q(traVar);
        traVar.setTextColor(i);
    }

    @Override // otb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
