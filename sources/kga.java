// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pga b;

    public /* synthetic */ kga(pga pgaVar, byte b) {
        this.a = b;
        this.b = pgaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pga pgaVar = this.b;
        switch (b) {
            case 0:
                kga kgaVar = pgaVar.e0;
                if (pgaVar.x != null) {
                    pgaVar.f0 = r1.S() / pgaVar.x.U();
                    oga ogaVar = pgaVar.R;
                    if (ogaVar != null) {
                        ogaVar.Zc = (pgaVar.x.U() - pgaVar.x.S()) / 1000;
                        pgaVar.R.n4();
                        gha seekBarWaveform = pgaVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = pgaVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            eg2 eg2Var = seekBarWaveform.n;
                            if (eg2Var != null) {
                                eg2Var.invalidate();
                            }
                        }
                    }
                    if (pgaVar.x.c0()) {
                        cn.r(kgaVar);
                        cn.h3(kgaVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                pgaVar.c();
                break;
            case 2:
                pgaVar.b();
                break;
            default:
                if (pgaVar.d == null) {
                    cn.g3(new kga(pgaVar, (byte) 2));
                    eg2 eg2Var2 = pgaVar.S;
                    if (eg2Var2 != null) {
                        eg2Var2.setVisibility(0);
                        pgaVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                break;
        }
    }
}
