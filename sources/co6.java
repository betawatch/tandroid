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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class co6 extends FrameLayout implements kvb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public bo6 M;
    public final int N;
    public final jeb O;
    public boolean P;
    public final ao6 a;
    public final tta b;
    public final tta c;
    public final nvb d;
    public final uc0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public co6(Context context, int i, int i2, boolean z, nvb nvbVar) {
        super(context);
        this.L = -1;
        this.N = uic.t0;
        this.O = new jeb(null, false);
        this.d = nvbVar;
        this.I = svb.w0(svb.y6, nvbVar);
        this.J = svb.w0(svb.n6, nvbVar);
        this.K = i2;
        this.e = new uc0((nvb) null);
        ao6 ao6Var = new ao6(this, context, nvbVar);
        this.a = ao6Var;
        ao6Var.setRoundRadius(ul.M(23.0f));
        boolean z2 = fg6.a0;
        addView(ao6Var, n0f.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.b = ttaVar;
        qwb.W(ttaVar, svb.G6, nvbVar);
        ttaVar.setTextSize(17);
        ttaVar.setTypeface(ul.o());
        ttaVar.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z3 = fg6.a0;
        addView(ttaVar, n0f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        yt7.i(ttaVar);
        tta ttaVar2 = new tta(context);
        this.c = ttaVar2;
        ttaVar2.setTextSize(14);
        ttaVar2.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z4 = fg6.a0;
        addView(ttaVar2, n0f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = svb.Ki;
            kg0 f0 = svb.f0(svb.w0(i3, nvbVar), 1, -1);
            mwb M = qwb.M(i3);
            imageView.setBackground(f0);
            qwb.j(imageView, f0, null, M, nvbVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            qwb.s(imageView, svb.Ji, nvbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, n0f.e(60, 64, (fg6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new bf5(this, (byte) 24));
            imageView.setContentDescription(fg6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = svb.y6;
        nvb nvbVar = this.d;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(svb.n6, nvbVar);
        if (w0 == this.I && w02 == this.J) {
            return;
        }
        tta ttaVar = this.c;
        if (ttaVar != null) {
            int textColor = ttaVar.getTextColor();
            if (textColor == this.I) {
                ttaVar.setTextColor(w0);
            } else if (textColor == this.J) {
                ttaVar.setTextColor(w02);
            }
        }
        this.I = w0;
        this.J = w02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        tta ttaVar = this.c;
        tta ttaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            ttaVar2.l("", false);
            ttaVar.l("", false);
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
            boolean z2 = fg6.a0;
            ttaVar2.setLayoutParams(n0f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? c ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, fg6.a0 ? b + 68 : c ? 46 : 28, 0.0f));
            boolean z3 = fg6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? c ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = c ? 46 : 28;
            }
            ttaVar.setLayoutParams(n0f.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = fg6.a0;
                ttaVar2.setLayoutParams(n0f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, fg6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = fg6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                ttaVar.setLayoutParams(n0f.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            ao6 ao6Var = this.a;
            tta ttaVar = this.b;
            uc0 uc0Var = this.e;
            boolean z2 = true;
            tta ttaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = qh7.w5;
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
                    uc0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        ttaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        ttaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        ttaVar2.setTextColor(i3);
                        ttaVar2.l(this.w, false);
                    } else {
                        ttaVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!se2.T(chat) || chat.megagroup) {
                                ttaVar2.l(fg6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                ttaVar2.l(fg6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            ttaVar2.l(fg6.M0(2131748386, null), false);
                        } else if (se2.t0(chat)) {
                            ttaVar2.l(fg6.M0(2131748382, null), false);
                        } else {
                            ttaVar2.l(fg6.M0(2131748385, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    ao6Var.g(chat, uc0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = qh7.w5;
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
                    str2 = ijc.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            uc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                ttaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = ijc.r(user);
                }
                this.x = str2;
                ttaVar.l(f10.f(ttaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                ttaVar2.setTextColor(this.I);
                ttaVar2.l(this.w, false);
            } else {
                String q = ai3.q(user);
                if (user.bot) {
                    ttaVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        ttaVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        ttaVar2.l(fg6.M0(2131752920, null), false);
                    } else {
                        ttaVar2.l(fg6.M0(2131752921, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == uic.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || qh7.s1(i5).c0.containsKey(Long.valueOf(user.id)))) {
                        ttaVar2.setTextColor(this.J);
                        ttaVar2.l(fg6.M0(2131747501, null), false);
                    } else {
                        ttaVar2.setTextColor(this.I);
                        ttaVar2.l(fg6.d0(i5, user, null, null), false);
                    }
                } else {
                    ttaVar2.l(q, false);
                    ttaVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            ao6Var.g(user, uc0Var);
        }
    }

    public gf0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public jeb getStoryAvatarParams() {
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
                svb.k0.setColor(svb.w0(i, this.d));
            }
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? svb.k0 : svb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(64.0f) + (this.G ? 1 : 0), TLObject.FLAG_30));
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
        qwb.s(this.h, svb.bh, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, n0f.e(52, 64, (fg6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(bo6 bo6Var) {
        this.M = bo6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        tta ttaVar = this.b;
        qwb.q(ttaVar);
        ttaVar.setTextColor(i);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
