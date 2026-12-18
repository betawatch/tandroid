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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ov6 extends FrameLayout implements c6c {
    public TLRPC.FileLocation H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public final byte N;
    public int O;
    public nv6 P;
    public final int Q;
    public final job R;
    public boolean S;
    public final mv6 a;
    public final t3b b;
    public final t3b c;
    public final f6c d;
    public final ld0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public ov6(Context context, int i, int i2, boolean z, f6c f6cVar) {
        super(context);
        this.O = -1;
        this.Q = ztc.w0;
        this.R = new job(null, false);
        this.d = f6cVar;
        this.L = j6c.u0(j6c.s6, f6cVar);
        this.M = j6c.u0(j6c.h6, f6cVar);
        this.N = i2;
        this.e = new ld0((f6c) null);
        mv6 mv6Var = new mv6(this, context, f6cVar);
        this.a = mv6Var;
        mv6Var.setRoundRadius(cm.M(23.0f));
        boolean z2 = on6.a0;
        addView(mv6Var, zdf.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.b = t3bVar;
        m7c.W(t3bVar, j6c.A6, f6cVar);
        t3bVar.setTextSize(17);
        t3bVar.setTypeface(cm.o());
        t3bVar.setGravity((on6.a0 ? 5 : 3) | 48);
        boolean z3 = on6.a0;
        addView(t3bVar, zdf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        v18.i(t3bVar);
        t3b t3bVar2 = new t3b(context);
        this.c = t3bVar2;
        t3bVar2.setTextSize(14);
        t3bVar2.setGravity((on6.a0 ? 5 : 3) | 48);
        boolean z4 = on6.a0;
        addView(t3bVar2, zdf.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = j6c.Ei;
            w2a c0 = j6c.c0(j6c.u0(i3, f6cVar), 1, -1);
            i7c M = m7c.M(i3);
            imageView.setBackground(c0);
            m7c.j(imageView, c0, null, M, f6cVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            m7c.s(imageView, j6c.Di, f6cVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, zdf.e(60, 64, (on6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new ck5(this, (byte) 28));
            imageView.setContentDescription(on6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.S) {
            return;
        }
        int i = j6c.s6;
        f6c f6cVar = this.d;
        int u0 = j6c.u0(i, f6cVar);
        int u02 = j6c.u0(j6c.h6, f6cVar);
        if (u0 == this.L && u02 == this.M) {
            return;
        }
        t3b t3bVar = this.c;
        if (t3bVar != null) {
            int textColor = t3bVar.getTextColor();
            if (textColor == this.L) {
                t3bVar.setTextColor(u0);
            } else if (textColor == this.M) {
                t3bVar.setTextColor(u02);
            }
        }
        this.L = u0;
        this.M = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        t3b t3bVar = this.c;
        t3b t3bVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            t3bVar2.l("", false);
            t3bVar.l("", false);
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
            boolean z2 = on6.a0;
            t3bVar2.setLayoutParams(zdf.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? c ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, on6.a0 ? b + 68 : c ? 46 : 28, 0.0f));
            boolean z3 = on6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? c ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = c ? 46 : 28;
            }
            t3bVar.setLayoutParams(zdf.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = on6.a0;
                t3bVar2.setLayoutParams(zdf.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, on6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = on6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                t3bVar.setLayoutParams(zdf.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            mv6 mv6Var = this.a;
            t3b t3bVar = this.b;
            ld0 ld0Var = this.e;
            boolean z2 = true;
            t3b t3bVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = ep7.z5;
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
                    ld0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        t3bVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        t3bVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.L;
                    if (charSequence2 != null) {
                        t3bVar2.setTextColor(i3);
                        t3bVar2.l(this.w, false);
                    } else {
                        t3bVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!dg2.T(chat) || chat.megagroup) {
                                t3bVar2.l(on6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                t3bVar2.l(on6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            t3bVar2.l(on6.M0(2131748324, null), false);
                        } else if (dg2.t0(chat)) {
                            t3bVar2.l(on6.M0(2131748320, null), false);
                        } else {
                            t3bVar2.l(on6.M0(2131748323, null), false);
                        }
                    }
                    this.H = fileLocation3;
                    mv6Var.g(chat, ld0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = ep7.z5;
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
                    str2 = muc.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            ld0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                t3bVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = muc.r(user);
                }
                this.x = str2;
                t3bVar.l(y40.f(t3bVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                t3bVar2.setTextColor(this.L);
                t3bVar2.l(this.w, false);
            } else {
                String q = gl3.q(user);
                if (user.bot) {
                    t3bVar2.setTextColor(this.L);
                    if (this.K && !TextUtils.isEmpty(q)) {
                        t3bVar2.l(q, false);
                    } else if (user.bot_chat_history || this.I) {
                        t3bVar2.l(on6.M0(2131752921, null), false);
                    } else {
                        t3bVar2.l(on6.M0(2131752922, null), false);
                    }
                } else if (!this.K || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.Q;
                    if (j == ztc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || ep7.s1(i5).f0.containsKey(Long.valueOf(user.id)))) {
                        t3bVar2.setTextColor(this.M);
                        t3bVar2.l(on6.M0(2131747432, null), false);
                    } else {
                        t3bVar2.setTextColor(this.L);
                        t3bVar2.l(on6.d0(i5, user, null, null), false);
                    }
                } else {
                    t3bVar2.l(q, false);
                    t3bVar2.setTextColor(this.L);
                }
            }
            this.H = fileLocation4;
            mv6Var.g(user, ld0Var);
        }
    }

    public xf0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public job getStoryAvatarParams() {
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
                j6c.i0.setColor(j6c.u0(i, this.d));
            }
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(68.0f) : 0), getMeasuredHeight() - 1, this.O >= 0 ? j6c.i0 : j6c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(64.0f) + (this.J ? 1 : 0), TLObject.FLAG_30));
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
        m7c.s(this.h, j6c.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, zdf.e(52, 64, (on6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(nv6 nv6Var) {
        this.P = nv6Var;
    }

    public void setDividerColor(int i) {
        this.O = i;
    }

    public void setIsAdmin(boolean z) {
        this.I = z;
    }

    public void setNameColor(int i) {
        t3b t3bVar = this.b;
        m7c.q(t3bVar);
        t3bVar.setTextColor(i);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
