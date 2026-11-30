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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qk6 extends FrameLayout implements hqb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public pk6 M;
    public final int N;
    public final f9b O;
    public boolean P;
    public final ok6 a;
    public final qoa b;
    public final qoa c;
    public final kqb d;
    public final rb0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public qk6(Context context, int i, int i2, boolean z, kqb kqbVar) {
        super(context);
        this.L = -1;
        this.N = pdc.t0;
        this.O = new f9b(null, false);
        this.d = kqbVar;
        this.I = pqb.v0(pqb.y6, kqbVar);
        this.J = pqb.v0(pqb.n6, kqbVar);
        this.K = i2;
        this.e = new rb0((kqb) null);
        ok6 ok6Var = new ok6(this, context, kqbVar);
        this.a = ok6Var;
        ok6Var.setRoundRadius(gl.M(23.0f));
        boolean z2 = sc6.a0;
        addView(ok6Var, que.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        this.b = qoaVar;
        nrb.W(qoaVar, pqb.G6, kqbVar);
        qoaVar.setTextSize(17);
        qoaVar.setTypeface(gl.o());
        qoaVar.setGravity((sc6.a0 ? 5 : 3) | 48);
        boolean z3 = sc6.a0;
        addView(qoaVar, que.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        ep7.i(qoaVar);
        qoa qoaVar2 = new qoa(context);
        this.c = qoaVar2;
        qoaVar2.setTextSize(14);
        qoaVar2.setGravity((sc6.a0 ? 5 : 3) | 48);
        boolean z4 = sc6.a0;
        addView(qoaVar2, que.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = pqb.Mi;
            hf0 f0 = pqb.f0(pqb.v0(i3, kqbVar), 1, -1);
            jrb M = nrb.M(i3);
            imageView.setBackground(f0);
            nrb.j(imageView, f0, null, M, kqbVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            nrb.s(imageView, pqb.Li, kqbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, que.e(60, 64, (sc6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new qb5(this, (byte) 24));
            imageView.setContentDescription(sc6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = pqb.y6;
        kqb kqbVar = this.d;
        int v0 = pqb.v0(i, kqbVar);
        int v02 = pqb.v0(pqb.n6, kqbVar);
        if (v0 == this.I && v02 == this.J) {
            return;
        }
        qoa qoaVar = this.c;
        if (qoaVar != null) {
            int textColor = qoaVar.getTextColor();
            if (textColor == this.I) {
                qoaVar.setTextColor(v0);
            } else if (textColor == this.J) {
                qoaVar.setTextColor(v02);
            }
        }
        this.I = v0;
        this.J = v02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        qoa qoaVar = this.c;
        qoa qoaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            qoaVar2.l("", false);
            qoaVar.l("", false);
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
            boolean z2 = sc6.a0;
            qoaVar2.setLayoutParams(que.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? a ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, sc6.a0 ? b + 68 : a ? 46 : 28, 0.0f));
            boolean z3 = sc6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? a ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = a ? 46 : 28;
            }
            qoaVar.setLayoutParams(que.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = sc6.a0;
                qoaVar2.setLayoutParams(que.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, sc6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = sc6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                qoaVar.setLayoutParams(que.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            ok6 ok6Var = this.a;
            qoa qoaVar = this.b;
            rb0 rb0Var = this.e;
            boolean z2 = true;
            qoa qoaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = ce7.s5;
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
                    rb0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        qoaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        qoaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        qoaVar2.setTextColor(i3);
                        qoaVar2.l(this.w, false);
                    } else {
                        qoaVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!fd2.T(chat) || chat.megagroup) {
                                qoaVar2.l(sc6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                qoaVar2.l(sc6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            qoaVar2.l(sc6.M0(2131748388, null), false);
                        } else if (fd2.t0(chat)) {
                            qoaVar2.l(sc6.M0(2131748384, null), false);
                        } else {
                            qoaVar2.l(sc6.M0(2131748387, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    ok6Var.g(chat, rb0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = ce7.s5;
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
                    str2 = cec.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            rb0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                qoaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = cec.r(user);
                }
                this.x = str2;
                qoaVar.l(b00.f(qoaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                qoaVar2.setTextColor(this.I);
                qoaVar2.l(this.w, false);
            } else {
                String q = fg3.q(user);
                if (user.bot) {
                    qoaVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        qoaVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        qoaVar2.l(sc6.M0(2131752919, null), false);
                    } else {
                        qoaVar2.l(sc6.M0(2131752920, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == pdc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || ce7.s1(i5).a0.containsKey(Long.valueOf(user.id)))) {
                        qoaVar2.setTextColor(this.J);
                        qoaVar2.l(sc6.M0(2131747545, null), false);
                    } else {
                        qoaVar2.setTextColor(this.I);
                        qoaVar2.l(sc6.d0(i5, user, null, null), false);
                    }
                } else {
                    qoaVar2.l(q, false);
                    qoaVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            ok6Var.g(user, rb0Var);
        }
    }

    public de0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public f9b getStoryAvatarParams() {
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
                pqb.k0.setColor(pqb.v0(i, this.d));
            }
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? pqb.k0 : pqb.j0);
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
        nrb.s(this.h, pqb.dh, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, que.e(52, 64, (sc6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(pk6 pk6Var) {
        this.M = pk6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        qoa qoaVar = this.b;
        nrb.q(qoaVar);
        qoaVar.setTextColor(i);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
