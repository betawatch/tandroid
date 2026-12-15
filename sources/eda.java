// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class eda extends k38 {
    public final /* synthetic */ smb c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ hda e;

    public eda(hda hdaVar, smb smbVar, Context context) {
        this.e = hdaVar;
        this.c = smbVar;
        this.d = context;
    }

    @Override // k38
    public final void a(rsc rscVar, Object obj) {
        rscVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override // k38
    public final int b() {
        return this.e.G.size();
    }

    @Override // k38
    public final Object e(rsc rscVar, int i) {
        hda hdaVar = this.e;
        dda ddaVar = new dda(this, this.c, this.d, hdaVar.I, new kp9(this, (byte) 6));
        ddaVar.setTag(Integer.valueOf(i));
        ddaVar.setShadowDrawable(hdaVar.s);
        ddaVar.setPadding(0, bm.M(16.0f), 0, 0);
        ddaVar.f(hdaVar.E, (gda) hdaVar.G.get(i));
        ddaVar.setListBottomPadding(hdaVar.d);
        rscVar.addView(ddaVar);
        hdaVar.H.add(ddaVar);
        return ddaVar;
    }

    @Override // k38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
