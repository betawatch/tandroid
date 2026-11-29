// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class eb5 implements v94 {
    public final w94 a;
    public final w94 b;
    public final fn0 c;
    public final fn0 d;
    public final npc e;
    public final na5 f;
    public boolean h;

    public eb5(npc npcVar, na5 na5Var) {
        r53 r53Var = r53.h;
        this.a = new w94(1, this, r53Var, 350L);
        this.b = new w94(2, this, r53Var, 350L);
        this.c = new fn0(0, this, r53Var, 350L, true);
        this.d = new fn0(3, this, r53Var, 350L, true);
        this.h = true;
        this.e = npcVar;
        this.f = na5Var;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        npc npcVar = this.e;
        if (i == 1) {
            npcVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            npcVar.setTranslationY(this.b.f);
        }
        fn0 fn0Var = this.d;
        fn0 fn0Var2 = this.c;
        if (i == 0) {
            npcVar.setAlpha(hm.R1(0.5f, 1.0f, fn0Var.e) * fn0Var2.e);
            npcVar.setScaleX(hm.R1(0.3f, 1.0f, f));
            npcVar.setScaleY(hm.R1(0.3f, 1.0f, f));
            npcVar.setVisibility(f > 0.0f ? 0 : 8);
        }
        if (i == 3) {
            npcVar.setAlpha(hm.R1(0.5f, 1.0f, fn0Var.e) * fn0Var2.e);
        }
        na5 na5Var = this.f;
        if (na5Var != null) {
            na5Var.run();
        }
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
