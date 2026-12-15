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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fq6 extends FrameLayout implements xxb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public eq6 M;
    public final int N;
    public final pgb O;
    public boolean P;
    public final dq6 a;
    public final wva b;
    public final wva c;
    public final ayb d;
    public final ad0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public fq6(Context context, int i, int i2, boolean z, ayb aybVar) {
        super(context);
        this.L = -1;
        this.N = glc.t0;
        this.O = new pgb(null, false);
        this.d = aybVar;
        this.I = eyb.u0(eyb.s6, aybVar);
        this.J = eyb.u0(eyb.h6, aybVar);
        this.K = i2;
        this.e = new ad0((ayb) null);
        dq6 dq6Var = new dq6(this, context, aybVar);
        this.a = dq6Var;
        dq6Var.setRoundRadius(bm.M(23.0f));
        boolean z2 = ii6.a0;
        addView(dq6Var, j3f.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        wva wvaVar = new wva(context);
        this.b = wvaVar;
        gzb.W(wvaVar, eyb.A6, aybVar);
        wvaVar.setTextSize(17);
        wvaVar.setTypeface(bm.o());
        wvaVar.setGravity((ii6.a0 ? 5 : 3) | 48);
        boolean z3 = ii6.a0;
        addView(wvaVar, j3f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        sv7.i(wvaVar);
        wva wvaVar2 = new wva(context);
        this.c = wvaVar2;
        wvaVar2.setTextSize(14);
        wvaVar2.setGravity((ii6.a0 ? 5 : 3) | 48);
        boolean z4 = ii6.a0;
        addView(wvaVar2, j3f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = eyb.Ei;
            xv9 c0 = eyb.c0(eyb.u0(i3, aybVar), 1, -1);
            czb M = gzb.M(i3);
            imageView.setBackground(c0);
            gzb.j(imageView, c0, null, M, aybVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            gzb.s(imageView, eyb.Di, aybVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, j3f.e(60, 64, (ii6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new rg5(this, (byte) 27));
            imageView.setContentDescription(ii6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = eyb.s6;
        ayb aybVar = this.d;
        int u0 = eyb.u0(i, aybVar);
        int u02 = eyb.u0(eyb.h6, aybVar);
        if (u0 == this.I && u02 == this.J) {
            return;
        }
        wva wvaVar = this.c;
        if (wvaVar != null) {
            int textColor = wvaVar.getTextColor();
            if (textColor == this.I) {
                wvaVar.setTextColor(u0);
            } else if (textColor == this.J) {
                wvaVar.setTextColor(u02);
            }
        }
        this.I = u0;
        this.J = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        wva wvaVar = this.c;
        wva wvaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            wvaVar2.l("", false);
            wvaVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        byte b = this.K;
        if (imageView != null) {
            boolean d = this.M.d(this, false);
            imageView.setVisibility(d ? 0 : 4);
            boolean z2 = ii6.a0;
            wvaVar2.setLayoutParams(j3f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? d ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ii6.a0 ? b + 68 : d ? 46 : 28, 0.0f));
            boolean z3 = ii6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? d ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = d ? 46 : 28;
            }
            wvaVar.setLayoutParams(j3f.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = ii6.a0;
                wvaVar2.setLayoutParams(j3f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ii6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = ii6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                wvaVar.setLayoutParams(j3f.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            dq6 dq6Var = this.a;
            wva wvaVar = this.b;
            ad0 ad0Var = this.e;
            boolean z2 = true;
            wva wvaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = mj7.w5;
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
                    ad0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        wvaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        wvaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        wvaVar2.setTextColor(i3);
                        wvaVar2.l(this.w, false);
                    } else {
                        wvaVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!bf2.T(chat) || chat.megagroup) {
                                wvaVar2.l(ii6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                wvaVar2.l(ii6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            wvaVar2.l(ii6.M0(2131748360, null), false);
                        } else if (bf2.t0(chat)) {
                            wvaVar2.l(ii6.M0(2131748356, null), false);
                        } else {
                            wvaVar2.l(ii6.M0(2131748359, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    dq6Var.g(chat, ad0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = mj7.w5;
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
                    str2 = tlc.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            ad0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                wvaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = tlc.r(user);
                }
                this.x = str2;
                wvaVar.l(o40.f(wvaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                wvaVar2.setTextColor(this.I);
                wvaVar2.l(this.w, false);
            } else {
                String q = si3.q(user);
                if (user.bot) {
                    wvaVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        wvaVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        wvaVar2.l(ii6.M0(2131752921, null), false);
                    } else {
                        wvaVar2.l(ii6.M0(2131752922, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == glc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || mj7.s1(i5).c0.containsKey(Long.valueOf(user.id)))) {
                        wvaVar2.setTextColor(this.J);
                        wvaVar2.l(ii6.M0(2131747468, null), false);
                    } else {
                        wvaVar2.setTextColor(this.I);
                        wvaVar2.l(ii6.d0(i5, user, null, null), false);
                    }
                } else {
                    wvaVar2.l(q, false);
                    wvaVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            dq6Var.g(user, ad0Var);
        }
    }

    public mf0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public pgb getStoryAvatarParams() {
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
                eyb.i0.setColor(eyb.u0(i, this.d));
            }
            canvas.drawLine(ii6.a0 ? 0.0f : bm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ii6.a0 ? bm.M(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? eyb.i0 : eyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + (this.G ? 1 : 0), TLObject.FLAG_30));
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
        gzb.s(this.h, eyb.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, j3f.e(52, 64, (ii6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(eq6 eq6Var) {
        this.M = eq6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        wva wvaVar = this.b;
        gzb.q(wvaVar);
        wvaVar.setTextColor(i);
    }

    @Override // xxb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
