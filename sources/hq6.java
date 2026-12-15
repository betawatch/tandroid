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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hq6 extends FrameLayout implements zxb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public gq6 M;
    public final int N;
    public final rgb O;
    public boolean P;
    public final fq6 a;
    public final yva b;
    public final yva c;
    public final cyb d;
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
    public hq6(Context context, int i, int i2, boolean z, cyb cybVar) {
        super(context);
        this.L = -1;
        this.N = ilc.t0;
        this.O = new rgb(null, false);
        this.d = cybVar;
        this.I = gyb.u0(gyb.s6, cybVar);
        this.J = gyb.u0(gyb.h6, cybVar);
        this.K = i2;
        this.e = new ad0((cyb) null);
        fq6 fq6Var = new fq6(this, context, cybVar);
        this.a = fq6Var;
        fq6Var.setRoundRadius(bm.M(23.0f));
        boolean z2 = ki6.a0;
        addView(fq6Var, l3f.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        yva yvaVar = new yva(context);
        this.b = yvaVar;
        izb.W(yvaVar, gyb.A6, cybVar);
        yvaVar.setTextSize(17);
        yvaVar.setTypeface(bm.o());
        yvaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z3 = ki6.a0;
        addView(yvaVar, l3f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        uv7.i(yvaVar);
        yva yvaVar2 = new yva(context);
        this.c = yvaVar2;
        yvaVar2.setTextSize(14);
        yvaVar2.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z4 = ki6.a0;
        addView(yvaVar2, l3f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = gyb.Ei;
            zv9 c0 = gyb.c0(gyb.u0(i3, cybVar), 1, -1);
            ezb M = izb.M(i3);
            imageView.setBackground(c0);
            izb.j(imageView, c0, null, M, cybVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            izb.s(imageView, gyb.Di, cybVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, l3f.e(60, 64, (ki6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new tg5(this, (byte) 27));
            imageView.setContentDescription(ki6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = gyb.s6;
        cyb cybVar = this.d;
        int u0 = gyb.u0(i, cybVar);
        int u02 = gyb.u0(gyb.h6, cybVar);
        if (u0 == this.I && u02 == this.J) {
            return;
        }
        yva yvaVar = this.c;
        if (yvaVar != null) {
            int textColor = yvaVar.getTextColor();
            if (textColor == this.I) {
                yvaVar.setTextColor(u0);
            } else if (textColor == this.J) {
                yvaVar.setTextColor(u02);
            }
        }
        this.I = u0;
        this.J = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        yva yvaVar = this.c;
        yva yvaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            yvaVar2.l("", false);
            yvaVar.l("", false);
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
            boolean z2 = ki6.a0;
            yvaVar2.setLayoutParams(l3f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? d ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ki6.a0 ? b + 68 : d ? 46 : 28, 0.0f));
            boolean z3 = ki6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? d ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = d ? 46 : 28;
            }
            yvaVar.setLayoutParams(l3f.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = ki6.a0;
                yvaVar2.setLayoutParams(l3f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ki6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = ki6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                yvaVar.setLayoutParams(l3f.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            fq6 fq6Var = this.a;
            yva yvaVar = this.b;
            ad0 ad0Var = this.e;
            boolean z2 = true;
            yva yvaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = oj7.w5;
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
                        yvaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        yvaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        yvaVar2.setTextColor(i3);
                        yvaVar2.l(this.w, false);
                    } else {
                        yvaVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!bf2.T(chat) || chat.megagroup) {
                                yvaVar2.l(ki6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                yvaVar2.l(ki6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            yvaVar2.l(ki6.M0(2131748360, null), false);
                        } else if (bf2.t0(chat)) {
                            yvaVar2.l(ki6.M0(2131748356, null), false);
                        } else {
                            yvaVar2.l(ki6.M0(2131748359, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    fq6Var.g(chat, ad0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = oj7.w5;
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
                    str2 = wlc.r(user);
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
                yvaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = wlc.r(user);
                }
                this.x = str2;
                yvaVar.l(o40.f(yvaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                yvaVar2.setTextColor(this.I);
                yvaVar2.l(this.w, false);
            } else {
                String q = si3.q(user);
                if (user.bot) {
                    yvaVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        yvaVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        yvaVar2.l(ki6.M0(2131752921, null), false);
                    } else {
                        yvaVar2.l(ki6.M0(2131752922, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == ilc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || oj7.s1(i5).c0.containsKey(Long.valueOf(user.id)))) {
                        yvaVar2.setTextColor(this.J);
                        yvaVar2.l(ki6.M0(2131747468, null), false);
                    } else {
                        yvaVar2.setTextColor(this.I);
                        yvaVar2.l(ki6.d0(i5, user, null, null), false);
                    }
                } else {
                    yvaVar2.l(q, false);
                    yvaVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            fq6Var.g(user, ad0Var);
        }
    }

    public mf0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public rgb getStoryAvatarParams() {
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
                gyb.i0.setColor(gyb.u0(i, this.d));
            }
            canvas.drawLine(ki6.a0 ? 0.0f : bm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? gyb.i0 : gyb.h0);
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
        izb.s(this.h, gyb.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, l3f.e(52, 64, (ki6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(gq6 gq6Var) {
        this.M = gq6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        yva yvaVar = this.b;
        izb.q(yvaVar);
        yvaVar.setTextColor(i);
    }

    @Override // zxb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
