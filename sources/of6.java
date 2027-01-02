// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class of6 extends y34 {
    public m8c A0;
    public final gf6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public fec z0;

    public of6(Context context, PointF pointF, int i, fec fecVar, m8c m8cVar, float f, int i2) {
        super(context, pointF);
        gf6 gf6Var = new gf6(context, f);
        this.v0 = gf6Var;
        gf6Var.setMaxWidth(i2);
        r(i, fecVar, m8cVar);
        gf6Var.e(0, this.x0);
        addView(gf6Var, f2i.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    public static String q(double d) {
        double abs = Math.abs(d);
        double floor = Math.floor(abs);
        String k = dja.k(new StringBuilder(""), (int) floor, "°");
        double floor2 = Math.floor((abs - floor) * 60.0d);
        StringBuilder sb = new StringBuilder(k);
        sb.append(floor2 <= 0.0d ? "0" : "");
        sb.append(floor2 < 10.0d ? "0" : "");
        String k2 = dja.k(sb, (int) floor2, "'");
        double floor3 = Math.floor(Math.floor(floor2) * 60.0d);
        StringBuilder sb2 = new StringBuilder(k2);
        sb2.append(floor3 <= 0.0d ? "0" : "");
        sb2.append(floor3 < 10.0d ? "0" : "");
        return dja.k(sb2, (int) floor3, "\"");
    }

    @Override // y34
    public final x34 a() {
        return new nf6(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override // y34
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // y34
    public z69 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new z69();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = dja.e(M, 2.0f, getPositionX(), scaleX);
        return new z69(e, dja.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // y34
    public float getStickyPaddingBottom() {
        return this.v0.N;
    }

    @Override // y34
    public float getStickyPaddingLeft() {
        return this.v0.M;
    }

    @Override // y34
    public float getStickyPaddingRight() {
        return this.v0.M;
    }

    @Override // y34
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

    public final void r(int i, fec fecVar, m8c m8cVar) {
        String str;
        this.z0 = fecVar;
        this.A0 = m8cVar;
        String str2 = null;
        if (fecVar instanceof pec) {
            dwb dwbVar = fecVar.geo;
            double d = dwbVar.lat;
            double d2 = dwbVar._long;
            StringBuilder sb = new StringBuilder(q(d));
            sb.append(d > 0.0d ? "N" : "S");
            sb.append(" ");
            sb.append(q(d2));
            sb.append(d2 > 0.0d ? "E" : "W");
            str = sb.toString();
        } else if (fecVar instanceof gfc) {
            String upperCase = fecVar.title.toUpperCase();
            str2 = ((gfc) fecVar).emoji;
            str = upperCase;
        } else {
            str = "";
        }
        gf6 gf6Var = this.v0;
        gf6Var.d(i, str2);
        gf6Var.setText(str);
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
