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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rm6 extends FrameLayout implements xsb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public qm6 M;
    public final int N;
    public final sbb O;
    public boolean P;
    public final pm6 a;
    public final era b;
    public final era c;
    public final atb d;
    public final bc0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public rm6(Context context, int i, int i2, boolean z, atb atbVar) {
        super(context);
        this.L = -1;
        this.N = dgc.t0;
        this.O = new sbb(null, false);
        this.d = atbVar;
        this.I = etb.v0(etb.y6, atbVar);
        this.J = etb.v0(etb.n6, atbVar);
        this.K = i2;
        this.e = new bc0((atb) null);
        pm6 pm6Var = new pm6(this, context, atbVar);
        this.a = pm6Var;
        pm6Var.setRoundRadius(gl.M(23.0f));
        boolean z2 = ue6.a0;
        addView(pm6Var, vxe.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        era eraVar = new era(context);
        this.b = eraVar;
        cub.W(eraVar, etb.G6, atbVar);
        eraVar.setTextSize(17);
        eraVar.setTypeface(gl.o());
        eraVar.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z3 = ue6.a0;
        addView(eraVar, vxe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        or7.i(eraVar);
        era eraVar2 = new era(context);
        this.c = eraVar2;
        eraVar2.setTextSize(14);
        eraVar2.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z4 = ue6.a0;
        addView(eraVar2, vxe.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = etb.Mi;
            rf0 f0 = etb.f0(etb.v0(i3, atbVar), 1, -1);
            ytb M = cub.M(i3);
            imageView.setBackground(f0);
            cub.j(imageView, f0, null, M, atbVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            cub.s(imageView, etb.Li, atbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, vxe.e(60, 64, (ue6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new sd5(this, (byte) 24));
            imageView.setContentDescription(ue6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.P) {
            return;
        }
        int i = etb.y6;
        atb atbVar = this.d;
        int v0 = etb.v0(i, atbVar);
        int v02 = etb.v0(etb.n6, atbVar);
        if (v0 == this.I && v02 == this.J) {
            return;
        }
        era eraVar = this.c;
        if (eraVar != null) {
            int textColor = eraVar.getTextColor();
            if (textColor == this.I) {
                eraVar.setTextColor(v0);
            } else if (textColor == this.J) {
                eraVar.setTextColor(v02);
            }
        }
        this.I = v0;
        this.J = v02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        era eraVar = this.c;
        era eraVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            eraVar2.l("", false);
            eraVar.l("", false);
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
            boolean z2 = ue6.a0;
            eraVar2.setLayoutParams(vxe.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? a ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ue6.a0 ? b + 68 : a ? 46 : 28, 0.0f));
            boolean z3 = ue6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? a ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = a ? 46 : 28;
            }
            eraVar.setLayoutParams(vxe.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = ue6.a0;
                eraVar2.setLayoutParams(vxe.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ue6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = ue6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                eraVar.setLayoutParams(vxe.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            pm6 pm6Var = this.a;
            era eraVar = this.b;
            bc0 bc0Var = this.e;
            boolean z2 = true;
            era eraVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = fg7.s5;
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
                    bc0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        eraVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        eraVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.I;
                    if (charSequence2 != null) {
                        eraVar2.setTextColor(i3);
                        eraVar2.l(this.w, false);
                    } else {
                        eraVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!ae2.T(chat) || chat.megagroup) {
                                eraVar2.l(ue6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                eraVar2.l(ue6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            eraVar2.l(ue6.M0(2131748385, null), false);
                        } else if (ae2.t0(chat)) {
                            eraVar2.l(ue6.M0(2131748381, null), false);
                        } else {
                            eraVar2.l(ue6.M0(2131748384, null), false);
                        }
                    }
                    this.E = fileLocation3;
                    pm6Var.g(chat, bc0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = fg7.s5;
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
                    str2 = rgc.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            bc0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                eraVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = rgc.r(user);
                }
                this.x = str2;
                eraVar.l(m00.f(eraVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                eraVar2.setTextColor(this.I);
                eraVar2.l(this.w, false);
            } else {
                String q = bh3.q(user);
                if (user.bot) {
                    eraVar2.setTextColor(this.I);
                    if (this.H && !TextUtils.isEmpty(q)) {
                        eraVar2.l(q, false);
                    } else if (user.bot_chat_history || this.F) {
                        eraVar2.l(ue6.M0(2131752919, null), false);
                    } else {
                        eraVar2.l(ue6.M0(2131752920, null), false);
                    }
                } else if (!this.H || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.N;
                    if (j == dgc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || fg7.s1(i5).a0.containsKey(Long.valueOf(user.id)))) {
                        eraVar2.setTextColor(this.J);
                        eraVar2.l(ue6.M0(2131747540, null), false);
                    } else {
                        eraVar2.setTextColor(this.I);
                        eraVar2.l(ue6.d0(i5, user, null, null), false);
                    }
                } else {
                    eraVar2.l(q, false);
                    eraVar2.setTextColor(this.I);
                }
            }
            this.E = fileLocation4;
            pm6Var.g(user, bc0Var);
        }
    }

    public ne0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public sbb getStoryAvatarParams() {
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
                etb.k0.setColor(etb.v0(i, this.d));
            }
            canvas.drawLine(ue6.a0 ? 0.0f : gl.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(68.0f) : 0), getMeasuredHeight() - 1, this.L >= 0 ? etb.k0 : etb.j0);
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
        cub.s(this.h, etb.dh, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, vxe.e(52, 64, (ue6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(qm6 qm6Var) {
        this.M = qm6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        era eraVar = this.b;
        cub.q(eraVar);
        eraVar.setTextColor(i);
    }

    @Override // xsb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
