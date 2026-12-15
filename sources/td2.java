// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class td2 {
    public final boolean a;
    public final ImageReceiver b;
    public final ad0 c;
    public final RectF d;
    public final e61 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public tv9 k;
    public int l;
    public lh6 m;
    public boolean n;
    public final float[] o;
    public final /* synthetic */ yd2 p;

    public td2(yd2 yd2Var, boolean z) {
        this.p = yd2Var;
        ImageReceiver imageReceiver = new ImageReceiver(yd2Var);
        this.b = imageReceiver;
        this.c = new ad0((rxb) null);
        this.d = new RectF();
        this.e = new e61(yd2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(bm.M(16.0f) / 2);
        if (yd2Var.O0) {
            imageReceiver.I();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M = i - bm.M(22.0f);
        this.j = bm.M(16.0f);
        StaticLayout X2 = yd2.X2(M, yd2.he, str);
        this.f = X2;
        if (X2 != null) {
            int M2 = bm.M(4.0f) + yd2.M1(X2);
            M -= M2;
            this.j = ms9.v(6.0f, M2, this.j);
        }
        int i2 = 0;
        boolean z = tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null : (userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null);
        this.i = z;
        StaticLayout staticLayout = null;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            ad0 ad0Var = this.c;
            ad0Var.o(tLObject);
            imageReceiver.U(tLObject, ad0Var, null);
            M -= bm.M(21.0f);
            this.j = ms9.v(21.0f, this.f == null ? bm.M(6.0f) : 0, this.j);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder S3 = yd2.S3(charSequence2);
        int i3 = i / 2;
        StaticLayout X22 = yd2.X2(M - (S3 == null ? 0 : bm.M(4.0f) + Math.min(i3, (int) Math.ceil(yd2.ie.measureText(S3, 0, S3.length())))), textPaint, charSequence);
        this.g = X22;
        if (X22 != null) {
            int M3 = bm.M(4.0f) + yd2.M1(X22);
            M -= M3;
            this.j = ((this.f != null || this.i) ? 0 : bm.M(6.0f)) + M3 + this.j;
        }
        if (M > bm.M(24.0f)) {
            TextPaint textPaint2 = yd2.ie;
            if (this.p.N6 == null) {
                M = Math.min(i3, M);
            }
            staticLayout = yd2.X2(M, textPaint2, S3);
        }
        this.h = staticLayout;
        if (staticLayout == null) {
            if (this.g == null && this.f == null) {
                return;
            }
            this.j -= bm.M(4.0f);
            return;
        }
        int i4 = this.j;
        if (this.f == null && !this.i && this.g == null) {
            i2 = bm.M(6.0f);
        }
        this.j = yd2.M1(this.h) + i2 + i4;
    }
}
