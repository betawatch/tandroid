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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ip6 extends FrameLayout implements bwb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public hp6 M;
    public final int N;
    public final zeb O;
    public boolean P;
    public final gp6 a;
    public final kua b;
    public final kua c;
    public final ewb d;
    public final zc0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public ip6(Context context, int i, int i2, boolean z, ewb ewbVar) {
        super(context);
        this.L = -1;
        this.N = djc.t0;
        this.O = new zeb(null, false);
        this.d = ewbVar;
        this.I = jwb.w0(jwb.y6, ewbVar);
        this.J = jwb.w0(jwb.n6, ewbVar);
        this.K = i2;
        this.e = new zc0((ewb) null);
        gp6 gp6Var = new gp6(this, context, ewbVar);
        this.a = gp6Var;
        gp6Var.setRoundRadius(am.M(23.0f));
        boolean z2 = jh6.a0;
        addView(gp6Var, b1f.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.b = kuaVar;
        hxb.W(kuaVar, jwb.G6, ewbVar);
        kuaVar.setTextSize(17);
        kuaVar.setTypeface(am.o());
        kuaVar.setGravity((jh6.a0 ? 5 : 3) | 48);
        boolean z3 = jh6.a0;
        addView(kuaVar, b1f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        ru7.i(kuaVar);
        kua kuaVar2 = new kua(context);
        this.c = kuaVar2;
        kuaVar2.setTextSize(14);
        kuaVar2.setGravity((jh6.a0 ? 5 : 3) | 48);
        boolean z4 = jh6.a0;
        addView(kuaVar2, b1f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = jwb.Ki;
            pg0 f0 = jwb.f0(jwb.w0(i3, ewbVar), 1, -1);
            dxb M = hxb.M(i3);
            imageView.setBackground(f0);
            hxb.j(imageView, f0, null, M, ewbVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            hxb.s(imageView, jwb.Ji, ewbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, b1f.e(60, 64, (jh6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new tf5(this, (byte) 27));
            imageView.setContentDescription(jh6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = jwb.y6;
        ewb ewbVar = this.d;
        int w0 = jwb.w0(i, ewbVar);
        int w02 = jwb.w0(jwb.n6, ewbVar);
        if (w0 == this.I && w02 == this.J) {
            return;
        }
        kua kuaVar = this.c;
        if (kuaVar != null) {
            int textColor = kuaVar.getTextColor();
            if (textColor == this.I) {
                kuaVar.setTextColor(w0);
            } else if (textColor == this.J) {
                kuaVar.setTextColor(w02);
            }
        }
        this.I = w0;
        this.J = w02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        kua kuaVar = this.c;
        kua kuaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            kuaVar2.l("", false);
            kuaVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        byte b = this.K;
        if (imageView != null) {
            boolean c = this.M.c(this, false);
            imageView.setVisibility(c ? 0 : 4);
            boolean z2 = jh6.a0;
            kuaVar2.setLayoutParams(b1f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? c ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, jh6.a0 ? b + 68 : c ? 46 : 28, 0.0f));
            boolean z3 = jh6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? c ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = c ? 46 : 28;
            }
            kuaVar.setLayoutParams(b1f.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = jh6.a0;
                kuaVar2.setLayoutParams(b1f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, jh6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = jh6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                kuaVar.setLayoutParams(b1f.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            gp6 gp6Var = this.a;
            kua kuaVar = this.b;
            zc0 zc0Var = this.e;
            boolean z2 = true;
            kua kuaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = li7.w5;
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
                    zc0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        kuaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        kuaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        kuaVar2.setTextColor(i3);
                        kuaVar2.l(this.w, false);
                    } else {
                        kuaVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!ve2.T(chat) || chat.megagroup) {
                                kuaVar2.l(jh6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                kuaVar2.l(jh6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            kuaVar2.l(jh6.M0(2131748369, null), false);
                        } else if (ve2.t0(chat)) {
                            kuaVar2.l(jh6.M0(2131748365, null), false);
                        } else {
                            kuaVar2.l(jh6.M0(2131748368, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    gp6Var.g(chat, zc0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = li7.w5;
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
                    str2 = rjc.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            zc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                kuaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = rjc.r(user);
                }
                this.x = str2;
                kuaVar.l(j10.f(kuaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                kuaVar2.setTextColor(this.I);
                kuaVar2.l(this.w, false);
            } else {
                String q = fi3.q(user);
                if (user.bot) {
                    kuaVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        kuaVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        kuaVar2.l(jh6.M0(2131752921, null), false);
                    } else {
                        kuaVar2.l(jh6.M0(2131752922, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == djc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || li7.s1(i5).c0.containsKey(Long.valueOf(user.id)))) {
                        kuaVar2.setTextColor(this.J);
                        kuaVar2.l(jh6.M0(2131747484, null), false);
                    } else {
                        kuaVar2.setTextColor(this.I);
                        kuaVar2.l(jh6.d0(i5, user, null, null), false);
                    }
                } else {
                    kuaVar2.l(q, false);
                    kuaVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            gp6Var.g(user, zc0Var);
        }
    }

    public lf0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public zeb getStoryAvatarParams() {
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
                jwb.k0.setColor(jwb.w0(i, this.d));
            }
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? jwb.k0 : jwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(64.0f) + (this.G ? 1 : 0), TLObject.FLAG_30));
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
        hxb.s(this.h, jwb.bh, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, b1f.e(52, 64, (jh6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(hp6 hp6Var) {
        this.M = hp6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        kua kuaVar = this.b;
        hxb.q(kuaVar);
        kuaVar.setTextColor(i);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
