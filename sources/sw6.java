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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sw6 extends FrameLayout implements hrd {
    public TLRPC.FileLocation H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public final byte N;
    public int O;
    public rw6 P;
    public final int Q;
    public final aqb R;
    public boolean S;
    public final qw6 a;
    public final i5b b;
    public final i5b c;
    public final krd d;
    public final je0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public sw6(int i, int i2, krd krdVar, Context context, boolean z) {
        super(context);
        this.O = -1;
        this.Q = mfe.w0;
        byte b = 0;
        this.R = new aqb(null, false);
        this.d = krdVar;
        this.L = ord.u0(ord.s6, krdVar);
        this.M = ord.u0(ord.h6, krdVar);
        this.N = i2;
        this.e = new je0((krd) null);
        qw6 qw6Var = new qw6(this, context, krdVar);
        this.a = qw6Var;
        qw6Var.setRoundRadius(an.M(23.0f));
        boolean z2 = qo6.a0;
        addView(qw6Var, tzg.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.b = i5bVar;
        qsd.W(i5bVar, ord.A6, krdVar);
        i5bVar.setTextSize(17);
        i5bVar.setTypeface(an.o());
        i5bVar.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z3 = qo6.a0;
        addView(i5bVar, tzg.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        e38.i(i5bVar);
        i5b i5bVar2 = new i5b(context);
        this.c = i5bVar2;
        i5bVar2.setTextSize(14);
        i5bVar2.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z4 = qo6.a0;
        addView(i5bVar2, tzg.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = ord.Ei;
            e4a d0 = ord.d0(ord.u0(i3, krdVar), 1, -1);
            msd M = qsd.M(i3);
            imageView.setBackground(d0);
            qsd.j(imageView, d0, null, M, krdVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            qsd.s(imageView, ord.Di, krdVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, tzg.e(60, 64, (qo6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new pw6(this, b));
            imageView.setContentDescription(qo6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.S) {
            return;
        }
        int i = ord.s6;
        krd krdVar = this.d;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(ord.h6, krdVar);
        if (u0 == this.L && u02 == this.M) {
            return;
        }
        i5b i5bVar = this.c;
        if (i5bVar != null) {
            int textColor = i5bVar.getTextColor();
            if (textColor == this.L) {
                i5bVar.setTextColor(u0);
            } else if (textColor == this.M) {
                i5bVar.setTextColor(u02);
            }
        }
        this.L = u0;
        this.M = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        i5b i5bVar = this.c;
        i5b i5bVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            i5bVar2.l("", false);
            i5bVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        byte b = this.N;
        if (imageView != null) {
            boolean c = this.P.c(this, false);
            imageView.setVisibility(c ? 0 : 4);
            boolean z2 = qo6.a0;
            i5bVar2.setLayoutParams(tzg.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? c ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, qo6.a0 ? b + 68 : c ? 46 : 28, 0.0f));
            boolean z3 = qo6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? c ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = c ? 46 : 28;
            }
            i5bVar.setLayoutParams(tzg.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = qo6.a0;
                i5bVar2.setLayoutParams(tzg.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, qo6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = qo6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                i5bVar.setLayoutParams(tzg.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
        TLRPC.UserStatus userStatus;
        TLRPC.FileLocation fileLocation2;
        TLObject tLObject = this.n;
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.User;
            qw6 qw6Var = this.a;
            i5b i5bVar = this.b;
            je0 je0Var = this.e;
            boolean z2 = true;
            i5b i5bVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = kq7.A5;
                        boolean z3 = (i & 2) != 0 && ((fileLocation = this.H) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation.volume_id == fileLocation3.volume_id && fileLocation.local_id == fileLocation3.local_id));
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
                    je0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        i5bVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        i5bVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.L;
                    if (charSequence2 != null) {
                        i5bVar2.setTextColor(i3);
                        i5bVar2.l(this.w, false);
                    } else {
                        i5bVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!yg2.T(chat) || chat.megagroup) {
                                i5bVar2.l(qo6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                i5bVar2.l(qo6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            i5bVar2.l(qo6.M0(2131748281, null), false);
                        } else if (yg2.t0(chat)) {
                            i5bVar2.l(qo6.M0(2131748277, null), false);
                        } else {
                            i5bVar2.l(qo6.M0(2131748280, null), false);
                        }
                    }
                    this.H = fileLocation3;
                    qw6Var.g(chat, je0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = kq7.A5;
                boolean z4 = (i & 2) != 0 && ((fileLocation2 = this.H) == null ? fileLocation4 != null : !(fileLocation4 != null && fileLocation2.volume_id == fileLocation4.volume_id && fileLocation2.local_id == fileLocation4.local_id));
                if (!z4 && (i & 4) != 0) {
                    TLRPC.UserStatus userStatus2 = user.status;
                    if ((userStatus2 != null ? userStatus2.expires : 0) != this.y) {
                        z4 = true;
                    }
                }
                if (z4 || this.s != null || this.x == null || (i & 1) == 0) {
                    str2 = null;
                } else {
                    str2 = zfe.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            je0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                i5bVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = zfe.r(user);
                }
                this.x = str2;
                i5bVar.l(w50.f(i5bVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                i5bVar2.setTextColor(this.L);
                i5bVar2.l(this.w, false);
            } else {
                String q = dm3.q(user);
                if (user.bot) {
                    i5bVar2.setTextColor(this.L);
                    if (this.K && !TextUtils.isEmpty(q)) {
                        i5bVar2.l(q, false);
                    } else if (user.bot_chat_history || this.I) {
                        i5bVar2.l(qo6.M0(2131752889, null), false);
                    } else {
                        i5bVar2.l(qo6.M0(2131752890, null), false);
                    }
                } else if (!this.K || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.Q;
                    if (j == mfe.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || kq7.w1(i5).f0.containsKey(Long.valueOf(user.id)))) {
                        i5bVar2.setTextColor(this.M);
                        i5bVar2.l(qo6.M0(2131747391, null), false);
                    } else {
                        i5bVar2.setTextColor(this.L);
                        i5bVar2.l(qo6.d0(i5, user, null, null), false);
                    }
                } else {
                    i5bVar2.l(q, false);
                    i5bVar2.setTextColor(this.L);
                }
            }
            this.H = fileLocation4;
            qw6Var.g(user, je0Var);
        }
    }

    public vg0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public aqb getStoryAvatarParams() {
        return this.R;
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
        if (this.J) {
            int i = this.O;
            if (i >= 0) {
                ord.i0.setColor(ord.u0(i, this.d));
            }
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(68.0f) : 0), getMeasuredHeight() - 1, this.O >= 0 ? ord.i0 : ord.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + (this.J ? 1 : 0), TLObject.FLAG_30));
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
        qsd.s(this.h, ord.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, tzg.e(52, 64, (qo6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(rw6 rw6Var) {
        this.P = rw6Var;
    }

    public void setDividerColor(int i) {
        this.O = i;
    }

    public void setIsAdmin(boolean z) {
        this.I = z;
    }

    public void setNameColor(int i) {
        i5b i5bVar = this.b;
        qsd.q(i5bVar);
        i5bVar.setTextColor(i);
    }

    @Override // hrd
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
