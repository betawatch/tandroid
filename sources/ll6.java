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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ll6 extends FrameLayout implements tqb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public kl6 M;
    public final int N;
    public final n9b O;
    public boolean P;
    public final jl6 a;
    public final yoa b;
    public final yoa c;
    public final wqb d;
    public final rc0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public ll6(Context context, int i, int i2, boolean z, wqb wqbVar) {
        super(context);
        this.L = -1;
        this.N = aec.t0;
        this.O = new n9b(null, false);
        this.d = wqbVar;
        this.I = brb.v0(brb.y6, wqbVar);
        this.J = brb.v0(brb.n6, wqbVar);
        this.K = i2;
        this.e = new rc0((wqb) null);
        jl6 jl6Var = new jl6(this, context, wqbVar);
        this.a = jl6Var;
        jl6Var.setRoundRadius(hm.L(23.0f));
        boolean z2 = nd6.a0;
        addView(jl6Var, dve.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.b = yoaVar;
        asb.W(yoaVar, brb.G6, wqbVar);
        yoaVar.setTextSize(17);
        yoaVar.setTypeface(hm.o());
        yoaVar.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z3 = nd6.a0;
        addView(yoaVar, dve.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        op7.i(yoaVar);
        yoa yoaVar2 = new yoa(context);
        this.c = yoaVar2;
        yoaVar2.setTextSize(14);
        yoaVar2.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z4 = nd6.a0;
        addView(yoaVar2, dve.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = brb.Mi;
            hg0 f0 = brb.f0(brb.v0(i3, wqbVar), 1, -1);
            wrb M = asb.M(i3);
            imageView.setBackground(f0);
            asb.j(imageView, f0, null, M, wqbVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            asb.s(imageView, brb.Li, wqbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, dve.e(60, 64, (nd6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new fc5(this, (byte) 25));
            imageView.setContentDescription(nd6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = brb.y6;
        wqb wqbVar = this.d;
        int v0 = brb.v0(i, wqbVar);
        int v02 = brb.v0(brb.n6, wqbVar);
        if (v0 == this.I && v02 == this.J) {
            return;
        }
        yoa yoaVar = this.c;
        if (yoaVar != null) {
            int textColor = yoaVar.getTextColor();
            if (textColor == this.I) {
                yoaVar.setTextColor(v0);
            } else if (textColor == this.J) {
                yoaVar.setTextColor(v02);
            }
        }
        this.I = v0;
        this.J = v02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        yoa yoaVar = this.c;
        yoa yoaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            yoaVar2.l("", false);
            yoaVar.l("", false);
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
            boolean z2 = nd6.a0;
            yoaVar2.setLayoutParams(dve.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? a ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, nd6.a0 ? b + 68 : a ? 46 : 28, 0.0f));
            boolean z3 = nd6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? a ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = a ? 46 : 28;
            }
            yoaVar.setLayoutParams(dve.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = nd6.a0;
                yoaVar2.setLayoutParams(dve.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, nd6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = nd6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                yoaVar.setLayoutParams(dve.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            jl6 jl6Var = this.a;
            yoa yoaVar = this.b;
            rc0 rc0Var = this.e;
            boolean z2 = true;
            yoa yoaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = ye7.t5;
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
                    rc0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        yoaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        yoaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        yoaVar2.setTextColor(i3);
                        yoaVar2.l(this.w, false);
                    } else {
                        yoaVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!de2.T(chat) || chat.megagroup) {
                                yoaVar2.l(nd6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                yoaVar2.l(nd6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            yoaVar2.l(nd6.M0(2131748364, null), false);
                        } else if (de2.t0(chat)) {
                            yoaVar2.l(nd6.M0(2131748360, null), false);
                        } else {
                            yoaVar2.l(nd6.M0(2131748363, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    jl6Var.g(chat, rc0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = ye7.t5;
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
                    str2 = nec.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            rc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                yoaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = nec.r(user);
                }
                this.x = str2;
                yoaVar.l(b10.f(yoaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                yoaVar2.setTextColor(this.I);
                yoaVar2.l(this.w, false);
            } else {
                String q = fh3.q(user);
                if (user.bot) {
                    yoaVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        yoaVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        yoaVar2.l(nd6.M0(2131752895, null), false);
                    } else {
                        yoaVar2.l(nd6.M0(2131752896, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == aec.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || ye7.t1(i5).a0.containsKey(Long.valueOf(user.id)))) {
                        yoaVar2.setTextColor(this.J);
                        yoaVar2.l(nd6.M0(2131747521, null), false);
                    } else {
                        yoaVar2.setTextColor(this.I);
                        yoaVar2.l(nd6.d0(i5, user, null, null), false);
                    }
                } else {
                    yoaVar2.l(q, false);
                    yoaVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            jl6Var.g(user, rc0Var);
        }
    }

    public df0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public n9b getStoryAvatarParams() {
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
                brb.k0.setColor(brb.v0(i, this.d));
            }
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? brb.k0 : brb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(64.0f) + (this.G ? 1 : 0), TLObject.FLAG_30));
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
        asb.s(this.h, brb.dh, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, dve.e(52, 64, (nd6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(kl6 kl6Var) {
        this.M = kl6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        yoa yoaVar = this.b;
        asb.q(yoaVar);
        yoaVar.setTextColor(i);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
