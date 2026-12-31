// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ghi extends asi {
    private static final ghi zzb;
    private isi zzA;
    private isi zzB;
    private isi zzC;
    private fni zzD;
    private int zzE;
    private int zzF;
    private pji zzG;
    private int zzH;
    private dhi zzI;
    private isi zzJ;
    private pji zzK;
    private int zzL;
    private int zzM;
    private int zzN;
    private int zzO;
    private int zzP;
    private int zzQ;
    private aoi zzR;
    private tgi zzS;
    private thi zzT;
    private qfi zzU;
    private ili zzV;
    private cni zzW;
    private oli zzX;
    private isi zzY;
    private int zzZ;
    private zli zzaa;
    private isi zzab;
    private boolean zzac;
    private boolean zzad;
    private int zzae;
    private zfi zzaf;
    private wmi zzag;
    private zki zzah;
    private yii zzai;
    private wli zzaj;
    private oni zzak;
    private aji zzal;
    private int zzam;
    private int zzan;
    private int zzao;
    private isi zzap;
    private poi zzaq;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private iki zzi;
    private jmi zzj;
    private fki zzk;
    private zji zzl;
    private zgi zzm;
    private gmi zzn;
    private mgi zzo;
    private xni zzp;
    private wji zzr;
    private goh zzs;
    private int zzv;
    private tli zzw;
    private isi zzz;
    private byte zzar = 2;
    private String zzq = "";
    private String zzt = "";
    private String zzu = "";
    private String zzx = "";
    private dsi zzy = bsi.d;

    static {
        ghi ghiVar = new ghi();
        zzb = ghiVar;
        asi.e(ghi.class, ghiVar);
    }

    public ghi() {
        wti wtiVar = wti.d;
        this.zzz = wtiVar;
        this.zzA = wtiVar;
        this.zzB = wtiVar;
        this.zzC = wtiVar;
        this.zzJ = wtiVar;
        this.zzY = wtiVar;
        this.zzab = wtiVar;
        this.zzap = wtiVar;
    }

    public static ehi m() {
        return (ehi) zzb.j();
    }

    public static ehi n(ghi ghiVar) {
        zri j = zzb.j();
        asi asiVar = j.a;
        if (!asiVar.equals(ghiVar)) {
            if (!j.b.g()) {
                asi asiVar2 = (asi) asiVar.h(4, null);
                vti.c.a(asiVar2.getClass()).c(asiVar2, j.b);
                j.b = asiVar2;
            }
            asi asiVar3 = j.b;
            vti.c.a(asiVar3.getClass()).c(asiVar3, ghiVar);
        }
        return (ehi) j;
    }

    public static /* synthetic */ void o(ghi ghiVar, int i) {
        ghiVar.zzd |= TLObject.FLAG_31;
        ghiVar.zzQ = i;
    }

    public static /* synthetic */ void p(ghi ghiVar, tgi tgiVar) {
        ghiVar.zzS = tgiVar;
        ghiVar.zze |= 2;
    }

    public static /* synthetic */ void q(ghi ghiVar, thi thiVar) {
        ghiVar.zzT = thiVar;
        ghiVar.zze |= 4;
    }

    public static void r(ghi ghiVar, qgi qgiVar) {
        isi isiVar = ghiVar.zzY;
        if (!((qqi) isiVar).a) {
            isiVar = asi.b(isiVar);
            ghiVar.zzY = isiVar;
        }
        isiVar.add(qgiVar);
    }

    public static /* synthetic */ void s(ghi ghiVar, zfi zfiVar) {
        ghiVar.zzaf = zfiVar;
        ghiVar.zze |= TLObject.FLAG_12;
    }

    public static /* synthetic */ void t(ghi ghiVar, long j) {
        ghiVar.zzd |= 2;
        ghiVar.zzg = j;
    }

    public static /* synthetic */ void u(ghi ghiVar, String str) {
        ghiVar.zzd |= 2048;
        ghiVar.zzq = str;
    }

    public static /* synthetic */ void v(ghi ghiVar, String str) {
        str.getClass();
        ghiVar.zzd |= TLObject.FLAG_14;
        ghiVar.zzt = str;
    }

    public static /* synthetic */ void w(ghi ghiVar, String str) {
        str.getClass();
        ghiVar.zzd |= 32768;
        ghiVar.zzu = str;
    }

    public static /* synthetic */ void x(ghi ghiVar, int i) {
        ghiVar.zzd |= 65536;
        ghiVar.zzv = i;
    }

    public static /* synthetic */ void y(ghi ghiVar, String str) {
        ghiVar.zzd |= 262144;
        ghiVar.zzx = str;
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzar);
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001@\u0000\u0002\u0001@@\u0000\t\u0001\u0001ဂ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဈ\u000e\nဉ\b\u000bဉ\t\fဉ\n\rဈ\u000b\u000eဉ\f\u000fဉ\r\u0010ဉ\u0011\u0011ဈ\u0012\u0012\u0016\u0013\u001b\u0014\u001b\u0015\u001b\u0016\u001b\u0017᠌\u0014\u0018ဉ\u0018\u0019\u001b\u001aဉ\u0019\u001b᠌\u001b\u001cင\u001c\u001dင\u001d\u001eင\u001e\u001fဆ\u001f ဉ !ဉ!\"ဉ##᠌\u0015$ဉ\u0016%ᐉ$&ဉ%'ဉ&(\u001b)᠌'*ဉ(+\u001b,᠌\u001a-ဇ).ဇ*/᠌+0ဉ,1င\u00172ဉ-3ဉ.4ဉ05ဉ16ဉ27᠌38᠌49᠌5:\u001b;ဈ\u000f<ဉ6=ဉ/>ဉ\u0013?ဉ\"@င\u0010", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", rfi.x, "zzi", "zzj", "zzk", "zzl", "zzm", "zzt", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzw", "zzx", "zzy", "zzz", lki.class, "zzA", cli.class, "zzB", fji.class, "zzC", ini.class, "zzE", hsi.x, "zzI", "zzJ", pji.class, "zzK", "zzM", bj5.s, "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzU", "zzF", wii.x, "zzG", "zzV", "zzW", "zzX", "zzY", qgi.class, "zzZ", jri.x, "zzaa", "zzab", wgi.class, "zzL", yj2.s, "zzac", "zzad", "zzae", wii.s, "zzaf", "zzH", "zzag", "zzah", "zzaj", "zzak", "zzal", "zzam", ojh.n, "zzan", jri.w, "zzao", fk7.n, "zzap", rni.class, "zzu", "zzaq", "zzai", "zzD", "zzT", "zzv"});
        }
        if (i2 == 3) {
            return new ghi();
        }
        if (i2 == 4) {
            return new ehi(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzar = asiVar == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final tgi l() {
        tgi tgiVar = this.zzS;
        return tgiVar == null ? tgi.n() : tgiVar;
    }
}
