// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pk6 extends n74 {
    public uac A0;
    public final hk6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public TLRPC.MessageMedia z0;

    public pk6(Context context, PointF pointF, int i, TLRPC.MessageMedia messageMedia, uac uacVar, float f, int i2) {
        super(context, pointF);
        hk6 hk6Var = new hk6(context, f);
        this.v0 = hk6Var;
        hk6Var.setMaxWidth(i2);
        r(i, messageMedia, uacVar);
        hk6Var.e(0, this.x0);
        addView(hk6Var, nqh.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    public static String q(double d) {
        double abs = Math.abs(d);
        double floor = Math.floor(abs);
        String k = emb.k(new StringBuilder(""), (int) floor, "°");
        double floor2 = Math.floor((abs - floor) * 60.0d);
        StringBuilder sb = new StringBuilder(k);
        sb.append(floor2 <= 0.0d ? "0" : "");
        sb.append(floor2 < 10.0d ? "0" : "");
        String k2 = emb.k(sb, (int) floor2, "'");
        double floor3 = Math.floor(Math.floor(floor2) * 60.0d);
        StringBuilder sb2 = new StringBuilder(k2);
        sb2.append(floor3 <= 0.0d ? "0" : "");
        sb2.append(floor3 < 10.0d ? "0" : "");
        return emb.k(sb2, (int) floor3, "\"");
    }

    @Override // n74
    public final m74 a() {
        return new ok6(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override // n74
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // n74
    public ie9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ie9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = g59.u(M, 2.0f, getPositionX(), scaleX);
        return new ie9(u, g59.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // n74
    public float getStickyPaddingBottom() {
        return this.v0.N;
    }

    @Override // n74
    public float getStickyPaddingLeft() {
        return this.v0.M;
    }

    @Override // n74
    public float getStickyPaddingRight() {
        return this.v0.M;
    }

    @Override // n74
    public float getStickyPaddingTop() {
        return this.v0.N;
    }

    public int getType() {
        return this.y0;
    }

    public int getTypesCount() {
        return this.v0.getTypesCount() - (!this.w0 ? 1 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k();
    }

    public final void r(int i, TLRPC.MessageMedia messageMedia, uac uacVar) {
        String str;
        this.z0 = messageMedia;
        this.A0 = uacVar;
        String str2 = null;
        if (messageMedia instanceof TLRPC.TL_messageMediaGeo) {
            t0c t0cVar = messageMedia.geo;
            double d = t0cVar.lat;
            double d2 = t0cVar._long;
            StringBuilder sb = new StringBuilder(q(d));
            sb.append(d > 0.0d ? "N" : "S");
            sb.append(" ");
            sb.append(q(d2));
            sb.append(d2 > 0.0d ? "E" : "W");
            str = sb.toString();
        } else if (messageMedia instanceof TLRPC.TL_messageMediaVenue) {
            String upperCase = messageMedia.title.toUpperCase();
            str2 = ((TLRPC.TL_messageMediaVenue) messageMedia).emoji;
            str = upperCase;
        } else {
            str = "";
        }
        hk6 hk6Var = this.v0;
        hk6Var.d(i, str2);
        hk6Var.setText(str);
        m();
    }

    public void setColor(int i) {
        this.w0 = true;
        this.x0 = i;
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.y0 = i;
        this.v0.e(i, this.x0);
    }
}
