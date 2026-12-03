// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class ta1 implements a16, Serializable {
    public static final Object NO_RECEIVER = sa1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient a16 reflected;
    private final String signature;

    public ta1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // a16
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // a16
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public a16 compute() {
        a16 a16Var = this.reflected;
        if (a16Var != null) {
            return a16Var;
        }
        a16 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public a16 computeReflected() {
        ce9.a.getClass();
        return this;
    }

    @Override // z06
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public b16 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return ce9.a(cls);
        }
        ce9.a.getClass();
        return new nz7(cls);
    }

    @Override // a16
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract a16 getReflected();

    @Override // a16
    public f16 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // a16
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // a16
    public g16 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // a16
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // a16
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // a16
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
