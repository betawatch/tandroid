// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class jef {
    public void a(vcf vcfVar, vcf vcfVar2) {
        vcfVar.b = vcfVar2;
    }

    public void b(vcf vcfVar, Thread thread) {
        vcfVar.a = thread;
    }

    public boolean c(vhf vhfVar, cpe cpeVar, cpe cpeVar2) {
        synchronized (vhfVar) {
            if (vhfVar.b != cpeVar) {
                return false;
            }
            vhfVar.b = cpeVar2;
            return true;
        }
    }

    public boolean d(vhf vhfVar, Object obj, Object obj2) {
        synchronized (vhfVar) {
            if (vhfVar.a != obj) {
                return false;
            }
            vhfVar.a = obj2;
            return true;
        }
    }

    public boolean e(vhf vhfVar, vcf vcfVar, vcf vcfVar2) {
        synchronized (vhfVar) {
            if (vhfVar.c != vcfVar) {
                return false;
            }
            vhfVar.c = vcfVar2;
            return true;
        }
    }
}
